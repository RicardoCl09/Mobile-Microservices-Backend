package com.corrvaltxmob.auth_service.domain.service;

import com.corrvaltxmob.auth_service.application.dto.LoginRequest;
import com.corrvaltxmob.auth_service.application.dto.RefreshRequest;
import com.corrvaltxmob.auth_service.application.dto.TokenResponse;

public interface AuthService {
    TokenResponse login(LoginRequest request);
    TokenResponse refresh(RefreshRequest request);
    void logout(String refreshToken);
}
