package com.example.demo.mapper;

import com.example.demo.model.dto.AuthResponseDto;
import com.example.demo.model.dto.UserRegistrationDto;
import com.example.demo.model.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface IUserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "passwordHash", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "role", ignore = true)
    User toEntity(UserRegistrationDto dto);

    @Mapping(target = "role", source = "user.role.name")
    AuthResponseDto toAuthResponseDto(User user, String token, String type, Long expiresIn);
}
