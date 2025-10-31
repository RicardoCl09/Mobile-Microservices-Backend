package com.corrvaltxmob.auth_service.application.dto;

import java.time.LocalDate;
import java.util.UUID;

import com.corrvaltxmob.auth_service.domain.model.UserRole;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserCreateDTO(
        @NotBlank String userName,
        @NotBlank String userDni,
        @NotBlank @Size(min = 8) String userPassword,
        @Email @NotBlank String userEmail,
        LocalDate userBirthDate,
        @NotNull UserRole userRole,
        Boolean userIsAcive,
        UUID userAgentId) {

}
