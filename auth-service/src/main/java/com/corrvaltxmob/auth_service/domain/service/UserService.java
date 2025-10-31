package com.corrvaltxmob.auth_service.domain.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.corrvaltxmob.auth_service.application.dto.UserCreateDTO;
import com.corrvaltxmob.auth_service.application.dto.UserResponseDTO;
import com.corrvaltxmob.auth_service.application.dto.UserUpdateDTO;

public interface UserService {
    UserResponseDTO create(UserCreateDTO dto);

    UserResponseDTO update(UserUpdateDTO dto);

    UserResponseDTO get(UUID id);

    Page<UserResponseDTO> list(Pageable pageable);

    void softDelete(UUID id, String deletedBy);

    // Creación a partid del evento AGENT_APPROVED
    void createFromAgentApproved(UUID agentId, String agentName);
}
