package com.corrvaltxmob.auth_service.application.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.corrvaltxmob.auth_service.application.dto.UserCreateDTO;
import com.corrvaltxmob.auth_service.application.dto.UserResponseDTO;
import com.corrvaltxmob.auth_service.application.dto.UserUpdateDTO;
import com.corrvaltxmob.auth_service.domain.model.User;

@Mapper(componentModel = "spring")
public interface Mappers {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "userLoginAttempts", constant = "0")
    @Mapping(target = "userLastLogin", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "deletedBy", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    User toUser(UserCreateDTO dto);

    UserResponseDTO toUserResponseDTO(User user);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateUserFromDto(UserUpdateDTO dto, @MappingTarget User user);
}
