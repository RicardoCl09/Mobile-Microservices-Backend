package com.corrvaltxmob.auth_service.application.messaging;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.corrvaltxmob.auth_service.domain.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class AgentApprovedListener {
    private final UserService userService;

    @KafkaListener(topics = "${app.topics.agent-approved}", groupId = "user-service")
    public void onMessage(ConsumerRecord<String, String> record) {
        try {
            var evt = new ObjectMapper().readValue(record.value(), AgentApprovedEvent.class);
            log.info("Recibido AgentApproved agentId={} name={}", evt.agentId(), evt.name());
            userService.createFromAgentApproved(evt.agentId(), evt.name());
        } catch (Exception e) {
            log.error("Error procesando AgentApproved: {}", e.getMessage(), e);
        }
    }
}
