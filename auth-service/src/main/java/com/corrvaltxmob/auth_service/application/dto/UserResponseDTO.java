package com.corrvaltxmob.auth_service.application.dto;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

import com.corrvaltxmob.auth_service.domain.model.UserRole;

public record UserResponseDTO(
                UUID id,
                String userName,
                String userDNI,
                String userEmail,
                LocalDate userBirthdate,
                UserRole userRole,
                boolean userIsActive,
                int userLoginAttempts,
                OffsetDateTime userLastLogin,
                OffsetDateTime updatedAt,
                OffsetDateTime createdAt,
                String deletedBy,
                OffsetDateTime deletedAt,
                UUID userAgentId) {

}
