package com.corrvaltxmob.auth_service.domain.model;

import java.time.OffsetDateTime;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UuidGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name = "refresh_tokens")
public class RefreshToken {
    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;

    @Column(name = "RTK_USER_ID", nullable = false)
    private UUID userId;

    @Column(name = "RTK_JTI", nullable = false)
    private UUID jti;

    @Column(name = "RTK_HASHED_TOKEN", nullable = false)
    private String hashedToken;

    @Column(name = "RTK_USU_AGE", nullable = false)
    private String userAgent;

    @Column(name = "RTK_DIR_IP", nullable = false)
    private String ipAddress;

    @Column(name = "RTK_RECOVADO", nullable = false)
    private boolean revoked = false;

    @Column(name = "RTK_FEC_EXPIRACION", nullable = false)
    private OffsetDateTime expiresAt;

    @CreationTimestamp
    @Column(name = "RTK_FEC_CREACION", nullable = false, updatable = false)
    private OffsetDateTime createdAt;
}
