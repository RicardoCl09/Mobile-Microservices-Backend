package com.corrvaltxmob.agent_service.application.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

import com.corrvaltxmob.agent_service.domain.model.Agent.EvaluationStatus;

public record AgentResponseDTO(UUID id, String name, EvaluationStatus evaluationStatus, OffsetDateTime createdAt,
        OffsetDateTime updatedAt) {

}
