package com.corrvaltxmob.auth_service.domain.service;

import java.time.OffsetDateTime;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.corrvaltxmob.auth_service.application.dto.UserCreateDTO;
import com.corrvaltxmob.auth_service.application.dto.UserResponseDTO;
import com.corrvaltxmob.auth_service.application.dto.UserUpdateDTO;
import com.corrvaltxmob.auth_service.application.mapper.Mappers;
import com.corrvaltxmob.auth_service.domain.model.User;
import com.corrvaltxmob.auth_service.domain.model.UserRole;
import com.corrvaltxmob.auth_service.domain.repository.UserRepository;
import com.corrvaltxmob.auth_service.infrastructure.exception.ConflictException;
import com.corrvaltxmob.auth_service.infrastructure.exception.NotFoundException;
import com.corrvaltxmob.auth_service.util.Passwords;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final Mappers mapper;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Override
    public UserResponseDTO create(UserCreateDTO dto) {
        if (dto.userEmail() != null && userRepository.existByEmail(dto.userEmail()))
        throw new ConflictException("Email already in use");
        if (dto.userDni() != null && userRepository.existByDni(dto.userDni()))
        throw new ConflictException("DNI already in use");

        User entity = mapper.toUser(dto);
        entity.setUserPassword(encoder.encode(dto.userPassword()));
        if (dto.userIsAcive() != null) entity.setUserIsActive(dto.userIsAcive());
        return mapper.toUserResponseDTO(userRepository.save(entity));
    }

    @Override
    public UserResponseDTO update(UserUpdateDTO dto) {
        User entity = userRepository.findById(dto.id())
        .orElseThrow(() -> new NotFoundException("User not found."));
        mapper.updateUserFromDto(dto, entity);
        if (dto.userPassword() != null) entity.setUserPassword(encoder.encode(dto.userPassword()));
        return mapper.toUserResponseDTO(userRepository.save(entity));
    }

    @Override
    public UserResponseDTO get(UUID id) {
        return userRepository.findById(id)
        .map(mapper::toUserResponseDTO)
        .orElseThrow(() -> new NotFoundException("User not found."));
    }

    @Override
    public Page<UserResponseDTO> list(Pageable pageable) {
        return userRepository.findAll(pageable).map(mapper::toUserResponseDTO);
    }

    @Override
    public void softDelete(UUID id, String deletedBy) {
        User entity = userRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("User not found."));
        entity.setUserIsActive(false);
        entity.setDeletedBy(deletedBy);
        entity.setDeletedAt(OffsetDateTime.now());
        userRepository.save(entity);
    }

    @Override
    @Transactional
    public void createFromAgentApproved(UUID agentId, String agentName) {
        if (userRepository.findByUserAgentId(agentId).isPresent()) return;
        String tempPassword = Passwords.random(12);
        User user = User.builder()
        .userName(agentName)
        .userPassword(tempPassword)
        .userRole(UserRole.AGENT)
        .userIsActive(true)
        .userAgentId(agentId)
        .build();
        userRepository.save(user);
    }

}
