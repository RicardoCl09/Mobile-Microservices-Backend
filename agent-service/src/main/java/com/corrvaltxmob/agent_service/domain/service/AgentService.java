package com.corrvaltxmob.agent_service.domain.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.corrvaltxmob.agent_service.application.dto.AgentCreateDTO;
import com.corrvaltxmob.agent_service.application.dto.AgentResponseDTO;

public interface AgentService {
    AgentResponseDTO create(AgentCreateDTO dto);
    AgentResponseDTO get(UUID id);
    Page<AgentResponseDTO> list(Pageable pageable);
    AgentResponseDTO approve(UUID id);
    AgentResponseDTO reject(UUID id);
}
