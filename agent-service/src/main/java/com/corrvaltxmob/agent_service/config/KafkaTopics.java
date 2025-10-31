package com.corrvaltxmob.agent_service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaTopics {
    @Value("${app.topics.agent-approved:agent.approved}")
    private String agentApproved;
    public String agentApproved() {
        return agentApproved;
    }
}
