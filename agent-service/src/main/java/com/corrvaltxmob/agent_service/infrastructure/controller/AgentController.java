package com.corrvaltxmob.agent_service.infrastructure.controller;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.corrvaltxmob.agent_service.application.dto.AgentCreateDTO;
import com.corrvaltxmob.agent_service.application.dto.AgentResponseDTO;
import com.corrvaltxmob.agent_service.domain.service.AgentService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/agents")
@RequiredArgsConstructor
public class AgentController {
    private final AgentService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AgentResponseDTO create(@Valid @RequestBody AgentCreateDTO dto) {
        return service.create(dto);
    }

    @GetMapping("/{id}")
    public AgentResponseDTO get(@PathVariable UUID id) {
        return service.get(id);
    }

    @GetMapping
    public Page<AgentResponseDTO> list(Pageable pageable) {
        return service.list(pageable);
    }

    @GetMapping("/{id}/approve")
    public AgentResponseDTO approve(@PathVariable UUID id) {
        return service.approve(id);
    }

    @GetMapping("/{id}/reject")
    public AgentResponseDTO reject(@PathVariable UUID id) {
        return service.reject(id);
    }
}
