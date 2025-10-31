package com.corrvaltxmob.agent_service.application.event;

import java.util.List;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.corrvaltxmob.agent_service.config.KafkaTopics;
import com.corrvaltxmob.agent_service.domain.model.AgentEventOutbox;
import com.corrvaltxmob.agent_service.domain.repository.AgentOutboxRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class OutboxPublisher {
    private final AgentOutboxRepository repository;
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final KafkaTopics topics;

    @Scheduled(fixedDelay = 5000)
    @Transactional
    public void publishPending() {
        List<AgentEventOutbox> batch = repository.findTop50ByDispatchedFalseOrderByCreatedAtAsc();
        for (var e : batch) {
            try {
                if ("AGENT_APPROVED".equals(e.getEventType())) {
                    kafkaTemplate.send(topics.agentApproved(), e.getAggregateId().toString(), e.getPayload());
                } else {
                    log.warn("Tipo de evento no soportado: {}", e.getEventType());
                }
                e.setDispatched(true);
                e.setLastError(null);
            } catch (Exception ex) {
                log.error("Error publicando evento {}: {}", e.getId(), ex.getMessage());
                e.setLastError(ex.getMessage());
            }
        }
        repository.saveAll(batch);
    }
}
