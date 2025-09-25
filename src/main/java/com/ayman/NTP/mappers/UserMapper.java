package com.ayman.NTP.mappers;

import com.ayman.NTP.model.entities.User;
import com.ayman.NTP.model.entities.dtos.RegisterUserRequest;
import com.ayman.NTP.model.entities.dtos.UserDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper
{
    UserDto toDto(User user);
    User toEntity(RegisterUserRequest request);
}
