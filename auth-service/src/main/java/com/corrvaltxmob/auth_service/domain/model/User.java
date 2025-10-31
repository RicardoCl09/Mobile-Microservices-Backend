package com.corrvaltxmob.auth_service.domain.model;

import java.time.LocalDate;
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
import jakarta.persistence.UniqueConstraint;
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
@Table(name = "usuarios", uniqueConstraints = {
        @UniqueConstraint(name = "UK_USU_CORR", columnNames = "USU_EMAIL"),
        @UniqueConstraint(name = "UK_USU_DNI", columnNames = "USU_DNI"),
        @UniqueConstraint(name = "UK_USU_AGE", columnNames = "USU_AGE_ID"),
})
public class User {
    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;

    @Column(name = "USU_NOMBRE", nullable = false)
    private String userName;

    @Column(name = "USU_DNI", unique = true)
    private String userDNI; // puede ser null para agentes recién creados

    @Column(name = "USU_PASSWORD", nullable = false)
    private String userPassword; // hash BCrypt

    @Column(name = "USU_EMAIL")
    private String userEmail; // puede ser null al provisionar

    @Column(name = "USU_FECHA_NACIMIENTO")
    private LocalDate userBirthdate; // null si no se conoce todavía

    @Enumerated(EnumType.STRING)
    @Column(name = "USU_ROL", nullable = false, length = 20)
    private UserRole userRole;

    @Column(name = "USU_ESTA_ACTIVO", nullable = false)
    private boolean userIsActive = true;

    @Column(name = "USU_INTENTOS_LOGIN", nullable = false)
    private int userLoginAttempts = 0;

    @Column(name = "USU_ULTIMO_LOGIN")
    private OffsetDateTime userLastLogin;

    @UpdateTimestamp
    @Column(name = "USU_FEC_ACTUALIZACION", nullable = false)
    private OffsetDateTime updatedAt;

    @CreationTimestamp
    @Column(name = "USU_FEC_CREACION", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @Column(name = "USU_ELIMINADO_POR")
    private String deletedBy;

    @Column(name = "USU_FEC_ELIMINACION")
    private OffsetDateTime deletedAt;

    // Referencia lógica al agente (proviene de agent-service)
    @Column(name = "USU_AGE_ID", unique = true)
    private UUID userAgentId;
}
