package com.corrvaltxmob.auth_service.application.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

public record UserCredentialsDTO(
    UUID id,
    String email,
    String passwordHash,
    String role,
    boolean active,
    int loginAttempts,
    OffsetDateTime deletedAt
) {

}
