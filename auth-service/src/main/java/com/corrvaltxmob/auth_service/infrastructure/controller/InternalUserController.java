package com.corrvaltxmob.auth_service.infrastructure.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.corrvaltxmob.auth_service.application.dto.UserCreateDTO;
import com.corrvaltxmob.auth_service.application.dto.UserResponseDTO;
import com.corrvaltxmob.auth_service.domain.service.UserService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/internal/users")
@RequiredArgsConstructor
public class InternalUserController {
    private final UserService service;

    // Pensado para ser llamado por auth-service en flujos de registro manuales
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponseDTO create(@Valid @RequestBody UserCreateDTO dto) {
        return service.create(dto);
    }
}
