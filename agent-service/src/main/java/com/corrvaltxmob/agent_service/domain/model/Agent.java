package com.corrvaltxmob.agent_service.domain.model;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.UuidGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "agentes")
public class Agent {
    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;

    @Column(name = "AGE_NOM", nullable = false)
    private String agentName;

    public enum EvaluationStatus {
        PENDING,
        APPROVED,
        REJECTED
    }

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "AGE_EST_EVAL", nullable = false)
    private EvaluationStatus evaluationStatus = EvaluationStatus.PENDING;
    
    public enum AgentStatus {
        ACTIVE,
        INACTIVE
    }
    
    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "AGE_EST", nullable = false)
    private AgentStatus status = AgentStatus.INACTIVE;

    @Column(name = "AGE_EVALUADO_POR")
    private String evaluatedBy;

    @Column(name = "AGE_FEC_EVAL")
    private LocalDateTime evaluatedAt;

    @Column(name = "AGE_CREADO_POR", nullable = false)
    private String createdBy;

    @CreationTimestamp
    @Column(name = "AGE_FEC_CREA", nullable = false)
    private OffsetDateTime createdAt;

    @Column(name = "AGE_ACTUALIZADO_POR")
    private String updatedBy;
    
    @UpdateTimestamp
    @Column(name = "AGE_FEC_ACTU")
    private OffsetDateTime updatedAt;

}
