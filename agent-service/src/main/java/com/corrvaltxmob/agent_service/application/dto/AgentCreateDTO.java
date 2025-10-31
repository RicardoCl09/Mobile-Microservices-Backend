package com.corrvaltxmob.agent_service.application.dto;

import jakarta.validation.constraints.NotBlank;

public record AgentCreateDTO(@NotBlank String name) {

}
