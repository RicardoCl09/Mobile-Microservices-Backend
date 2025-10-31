package com.corrvaltxmob.auth_service.infrastructure.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.corrvaltxmob.auth_service.application.dto.UserCredentialsDTO;
import com.corrvaltxmob.auth_service.domain.repository.UserRepository;
import com.corrvaltxmob.auth_service.infrastructure.exception.NotFoundException;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/internal/users")
@RequiredArgsConstructor
public class InternalQueryController {

    private final UserRepository userRepository;

    @GetMapping("/credentials")
    public UserCredentialsDTO findCredentialsByEmail(@RequestParam String email) {
        var u = userRepository.findByUserEmail(email)
            .orElseThrow(() -> new NotFoundException("Usuario no encontraod"));
        return new UserCredentialsDTO(u.getId(), u.getUserEmail(), u.getUserPassword(), u.getUserRole().name(), u.isUserIsActive(), u.getUserLoginAttempts(), u.getDeletedAt());
    }

}
