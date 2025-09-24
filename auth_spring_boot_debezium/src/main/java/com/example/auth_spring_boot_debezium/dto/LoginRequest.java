package com.example.auth_spring_boot_debezium.dto;

public record LoginRequest(
        String username,
        String password
)
{
}