package com.corrvaltxmob.auth_service.application.dto;

import java.time.LocalDate;
import java.util.UUID;

import com.corrvaltxmob.auth_service.domain.model.UserRole;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserUpdateDTO(
    @NotNull UUID id,
    String userName,
    String userDni,
    @Size(min = 8) String userPassword,
    @Email String userEmail,
    LocalDate userBirthDate,
    UserRole userRole,
    Boolean userIsActive,
    Integer userLoginAttempts
) {}
