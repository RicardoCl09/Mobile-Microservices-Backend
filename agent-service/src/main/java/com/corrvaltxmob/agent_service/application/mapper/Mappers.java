package com.corrvaltxmob.agent_service.application.mapper;

import org.mapstruct.Mapper;

import com.corrvaltxmob.agent_service.application.dto.AgentCreateDTO;
import com.corrvaltxmob.agent_service.application.dto.AgentResponseDTO;
import com.corrvaltxmob.agent_service.domain.model.Agent;

@Mapper(componentModel = "spring")
public interface Mappers {
    Agent toAgent(AgentCreateDTO dto);
    AgentResponseDTO toAgentResponseDTO(Agent agent);
}
