package com.optum.max.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CreateUserRequest(
        @NotBlank(message = "Name is required") String name,
        @Email(message = "Email should be valid") String email
) {}
