package com.corrvaltxmob.agent_service.domain.service;

import java.time.OffsetDateTime;
import java.util.UUID;

import org.flywaydb.core.internal.util.JsonUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.corrvaltxmob.agent_service.application.dto.AgentCreateDTO;
import com.corrvaltxmob.agent_service.application.dto.AgentResponseDTO;
import com.corrvaltxmob.agent_service.application.event.AgentApprovedEvent;
import com.corrvaltxmob.agent_service.application.mapper.Mappers;
import com.corrvaltxmob.agent_service.domain.model.Agent;
import com.corrvaltxmob.agent_service.domain.model.AgentEventOutbox;
import com.corrvaltxmob.agent_service.domain.repository.AgentOutboxRepository;
import com.corrvaltxmob.agent_service.domain.repository.AgentRepository;
import com.corrvaltxmob.agent_service.infrastructure.exception.ConflictException;
import com.corrvaltxmob.agent_service.infrastructure.exception.NotFoundException;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AgentServiceImpl implements AgentService {

    private final AgentRepository agentRepository;
    private final AgentOutboxRepository outboxRepository;
    private final Mappers mapper;

    @Override
    public AgentResponseDTO create(AgentCreateDTO dto) {
        Agent agent = mapper.toAgent(dto);
        agent.setEvaluationStatus(Agent.EvaluationStatus.PENDING);
        return mapper.toAgentResponseDTO(agentRepository.save(agent));
    }

    @Override
    public AgentResponseDTO get(UUID id) {
        return agentRepository.findById(id)
        .map(mapper::toAgentResponseDTO)
        .orElseThrow(() -> new NotFoundException("Agent not found."));
    }

    @Override
    public Page<AgentResponseDTO> list(Pageable pageable) {
        return agentRepository.findAll(pageable).map(mapper::toAgentResponseDTO);
    }

    @Override
    @Transactional
    public AgentResponseDTO approve(UUID id) {
        Agent a = agentRepository.findById(id).orElseThrow(() -> new NotFoundException("Agent not found."));
        if (a.getEvaluationStatus() == Agent.EvaluationStatus.APPROVED) throw new ConflictException("Evaluation already approved.");
        a.setEvaluationStatus(Agent.EvaluationStatus.APPROVED);
        Agent saved = agentRepository.save(a);

        // Registrar evento en outbox
        AgentApprovedEvent evt = new AgentApprovedEvent(saved.getId(), saved.getAgentName(), OffsetDateTime.now());
        AgentEventOutbox out = AgentEventOutbox.builder()
        .aggregateId(saved.getId())
        .eventType("AGENT_APPROVED")
        .payload(JsonUtils.toJson(evt))
        .build();
        outboxRepository.save(out);
        return mapper.toAgentResponseDTO(saved);

    }

    @Override
    @Transactional
    public AgentResponseDTO reject(UUID id) {
        Agent a = agentRepository.findById(id).orElseThrow(() -> new NotFoundException("Agent not found."));
        if (a.getEvaluationStatus() == Agent.EvaluationStatus.REJECTED) throw new ConflictException("Agent already rejected.");
        a.setEvaluationStatus(Agent.EvaluationStatus.REJECTED);
        return mapper.toAgentResponseDTO(agentRepository.save(a));
    }

}
