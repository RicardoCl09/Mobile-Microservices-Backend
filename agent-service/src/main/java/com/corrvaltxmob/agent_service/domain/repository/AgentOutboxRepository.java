package com.corrvaltxmob.agent_service.domain.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.corrvaltxmob.agent_service.domain.model.AgentEventOutbox;

public interface AgentOutboxRepository extends JpaRepository<AgentEventOutbox, UUID> {
    List<AgentEventOutbox> findTop50ByDispatchedFalseOrderByCreatedAtAsc();

}
