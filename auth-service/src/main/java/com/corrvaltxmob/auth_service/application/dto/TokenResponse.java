package com.corrvaltxmob.auth_service.application.dto;

public record TokenResponse(
    String accessToken,
    long expiresIn,
    String refreshToken,
    String tokenType
) {

}
