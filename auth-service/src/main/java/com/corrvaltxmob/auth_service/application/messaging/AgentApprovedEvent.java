package com.corrvaltxmob.auth_service.application.messaging;

import java.time.OffsetDateTime;
import java.util.UUID;

public record AgentApprovedEvent(UUID agentId, String name, OffsetDateTime approvedAt) {

}
