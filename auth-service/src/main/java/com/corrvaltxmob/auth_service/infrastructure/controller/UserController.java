package com.corrvaltxmob.auth_service.infrastructure.controller;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.corrvaltxmob.auth_service.application.dto.UserResponseDTO;
import com.corrvaltxmob.auth_service.application.dto.UserUpdateDTO;
import com.corrvaltxmob.auth_service.domain.service.UserService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService service;

    @GetMapping("/{id}")
    public UserResponseDTO get(@PathVariable UUID id) {
        return service.get(id);
    }

    @GetMapping()
    public Page<UserResponseDTO> list(Pageable pageable) {
        return service.list(pageable);
    }

    @PutMapping
    public UserResponseDTO update(@Valid @RequestBody UserUpdateDTO dto) {
        return service.update(dto);
    }

    public void softDelete(@PathVariable UUID id, @RequestHeader(name = "X-Deleted-by", required = false) String deletedBy) {
        service.softDelete(id, deletedBy != null ? deletedBy : "system");
    }
}
