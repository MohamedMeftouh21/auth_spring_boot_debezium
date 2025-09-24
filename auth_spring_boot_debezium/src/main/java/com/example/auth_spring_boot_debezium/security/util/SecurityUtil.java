package com.example.auth_spring_boot_debezium.security.util;

import lombok.experimental.UtilityClass;
import org.springframework.security.core.context.SecurityContextHolder;

import com.example.auth_spring_boot_debezium.security.dto.CustomUserDetails;

@UtilityClass
public class SecurityUtil {

    public CustomUserDetails getCurrentUser() {
        return SecurityContextHolder.getContext().getAuthentication() != null
                ? (CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()
                : null;
    }

}