package com.corrvaltxmob.auth_service.domain.service;

import java.time.OffsetDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.corrvaltxmob.auth_service.application.client.UserClient;
import com.corrvaltxmob.auth_service.application.dto.LoginRequest;
import com.corrvaltxmob.auth_service.application.dto.RefreshRequest;
import com.corrvaltxmob.auth_service.application.dto.TokenResponse;
import com.corrvaltxmob.auth_service.application.jwt.JwtUtil;
import com.corrvaltxmob.auth_service.domain.model.RefreshToken;
import com.corrvaltxmob.auth_service.domain.repository.RefreshTokenRepository;
import com.corrvaltxmob.auth_service.infrastructure.exception.TooManyAttemptsException;
import com.corrvaltxmob.auth_service.infrastructure.exception.UnauthorizedException;
import com.corrvaltxmob.auth_service.util.HashUtils;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserClient userClient;
    private final JwtUtil jwt;
    private final RefreshTokenRepository refreshTokenRepository;
    private final BCryptPasswordEncoder enconder = new BCryptPasswordEncoder();

    @Value("${app.jwt.refresh-token-days}")
    private long refreshDays;

    @Override
    @Transactional
    public TokenResponse login(LoginRequest request) {
        var user = userClient.findCredentialsByEmail(request.email());
        if (user == null)
            throw new UnauthorizedException("Credenciales inválidas");

        if (user.deletedAt() != null || !user.active())
            throw new UnauthorizedException("Usuario inactivo o eliminado");

        if (user.loginAttempts() > 7)
            throw new TooManyAttemptsException("Cuenta bloqueada por múltiples intentos fallidos.");

        if (!enconder.matches(request.password(), user.passwordHash()))
            throw new UnauthorizedException("Credenciales inválidas");

        UUID jti = UUID.randomUUID();
        String access = jwt.generateAccessToken(user.id(), user.email(), user.role(), jti);

        // Crear refresh token opaco (UUID -> lo almacenamos hasheado)
        UUID refreshRaw = UUID.randomUUID();
        String refreshToken = refreshRaw.toString();
        var entity = RefreshToken.builder()
                .userId(user.id())
                .jti(jti)
                .hashedToken(HashUtils.sha256(refreshToken))
                .userAgent(request.userAgent())
                .ipAddress(request.ip())
                .expiresAt(OffsetDateTime.now().plusDays(refreshDays))
                .build();
        refreshTokenRepository.save(entity);
        return new TokenResponse(access, 60L * 15, refreshToken, "Bearer");
    }

    @Override
    @Transactional
    public TokenResponse refresh(RefreshRequest request) {
        String raw = request.refreshToken();
        var hashed = HashUtils.sha256(raw);
        var entity = refreshTokenRepository.findAll().stream()
                .filter(rt -> !rt.isRevoked() && rt.getHashedToken().equals(hashed))
                .findFirst()
                .orElseThrow(() -> new UnauthorizedException("Refresh inválido"));

        if (entity.getExpiresAt().isBefore(OffsetDateTime.now()))
            throw new UnauthorizedException("Refresh expirado");

        UUID newJti = UUID.randomUUID();
        // En un esquema de rotación: revocar el anterior
        entity.setRevoked(true);
        refreshTokenRepository.save(entity);

        // Nuevo refresh token
        UUID refreshRaw = UUID.randomUUID();
        String refreshToken = refreshRaw.toString();
        var newEntity = RefreshToken.builder()
                .userId(entity.getUserId())
                .jti(newJti)
                .hashedToken(HashUtils.sha256(refreshToken))
                .expiresAt(OffsetDateTime.now().plusDays(refreshDays))
                .build();
        refreshTokenRepository.save(newEntity);

        // Generar nuevo access token
        String access = jwt.generateAccessToken(entity.getUserId(), null, "AGENT", newJti);
        return new TokenResponse(access, 60L * 15, refreshToken, "Bearer");
    }

    @Override
    @Transactional
    public void logout(String refreshToken) {
        String hashed = HashUtils.sha256(refreshToken);
        refreshTokenRepository.findAll().stream()
                .filter(rt -> rt.getHashedToken().equals(hashed) && !rt.isRevoked())
                .findFirst()
                .ifPresent(rt -> {
                    rt.setRevoked(true);
                    refreshTokenRepository.save(rt);
                });
    }

}
