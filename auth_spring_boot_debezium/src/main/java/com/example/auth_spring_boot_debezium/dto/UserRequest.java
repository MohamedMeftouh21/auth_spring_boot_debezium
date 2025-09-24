package com.example.auth_spring_boot_debezium.dto;

public record UserRequest(
        String username,
        String email,
        String password
)
{
}