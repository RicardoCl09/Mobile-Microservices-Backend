package com.corrvaltxmob.auth_service.domain.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.corrvaltxmob.auth_service.domain.model.User;

public interface UserRepository extends JpaRepository<User, UUID> {
    boolean existByEmail(String email);
    boolean existByDni(String dni);
    Optional<User> findByUserEmail(String email);
    Optional<User> findByUserAgentId(UUID userAgentId);
}
