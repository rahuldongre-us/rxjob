package com.optum.max.service;

import org.springframework.stereotype.Service;

import com.optum.max.dto.CreateUserRequest;
import com.optum.max.dto.UserDto;
import com.optum.max.entity.User;
import com.optum.max.mapper.UserMapper;
import com.optum.max.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserDto createUser(CreateUserRequest userDto) {
        User user = UserMapper.toEntity(userDto);
        User saved = userRepository.save(user);
        return UserMapper.toDto(saved);
    }

    public UserDto getUserById(Integer id) {
        return userRepository.findById(id)
                .map(UserMapper::toDto)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
