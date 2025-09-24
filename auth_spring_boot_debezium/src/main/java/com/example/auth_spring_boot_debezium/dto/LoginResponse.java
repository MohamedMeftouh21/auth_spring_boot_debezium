package com.example.auth_spring_boot_debezium.dto;

import lombok.Builder;

import java.util.Date;

@Builder
public record LoginResponse(
      String token,
      String tokenType,
      Date expirationDate
)
{
}