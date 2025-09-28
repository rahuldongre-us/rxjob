package com.optum.max.mapper;

import com.optum.max.dto.CreateUserRequest;
import com.optum.max.dto.UserDto;
import com.optum.max.entity.User;

public class UserMapper {
    public static UserDto toDto(User user) {
        return new UserDto(user.getId(), user.getName(), user.getEmail());
    }

    public static User toEntity(CreateUserRequest dto) {
        return User.builder()
                .name(dto.name())
                .email(dto.email())
                .build();
    }
}
