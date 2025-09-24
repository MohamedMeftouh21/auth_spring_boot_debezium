package com.example.auth_spring_boot_debezium.dto;

import lombok.Builder;

@Builder
public record UserResponse(
        Long id,
        String username,
        String email
)
{
}