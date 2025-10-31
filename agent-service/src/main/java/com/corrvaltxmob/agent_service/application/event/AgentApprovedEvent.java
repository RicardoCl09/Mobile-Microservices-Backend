package com.corrvaltxmob.agent_service.application.event;

import java.time.OffsetDateTime;
import java.util.UUID;

public record AgentApprovedEvent(
    UUID agentId,
    String name,
    OffsetDateTime approvedAt
) {

}
