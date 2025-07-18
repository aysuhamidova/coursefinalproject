package com.example.coursep.mapper;

import com.example.coursep.dto.request.RegisterRequestDto;
import com.example.coursep.dto.response.RegisterResponseDto;
import com.example.coursep.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "id", ignore = true)
    User mapToUser(RegisterRequestDto registerRequestDto);
    RegisterResponseDto mapToRegisterResponseDto(User user);
    @Mapping(target = "id", ignore = true)
    void updateUser(@MappingTarget User user, RegisterRequestDto registerRequestDto);
}
