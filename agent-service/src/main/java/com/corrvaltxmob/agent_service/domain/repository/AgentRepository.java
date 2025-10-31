package com.corrvaltxmob.agent_service.domain.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.corrvaltxmob.agent_service.domain.model.Agent;

public interface AgentRepository extends JpaRepository<Agent, UUID> {

}
