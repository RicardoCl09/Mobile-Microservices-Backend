package com.corrvaltxmob.auth_service.application.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
    @NotBlank String email,
    @NotBlank String password,
    String userAgent,
    String ip
) {
}
