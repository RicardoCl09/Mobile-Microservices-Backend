package com.corrvaltxmob.auth_service.domain.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.corrvaltxmob.auth_service.domain.model.RefreshToken;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, UUID> {
    Optional<RefreshToken> findByJtiAndRevokedFalse(UUID jti);
}
