package com.corrvaltxmob.agent_service.application.dto;

import jakarta.validation.constraints.NotNull;

public record AgentStateUpdateDTO(@NotNull String action) {

}
