package com.example.auth_spring_boot_debezium.constant;


import lombok.experimental.UtilityClass;

@UtilityClass
public class AuthConstants {
    public final String LOGIN_URL = "/api/v1/auth/login";
    public final String REGISTRATION_URL = "/api/v1/auth/register";
   

    public final String HEADER_AUTHORIZATION = "Authorization";
    public final String TOKEN_TYPE_BEARER = "Bearer ";
}