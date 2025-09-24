package com.example.auth_spring_boot_debezium.controller;



import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.auth_spring_boot_debezium.constant.AuthConstants;
import com.example.auth_spring_boot_debezium.dto.ApiResponse;
import com.example.auth_spring_boot_debezium.dto.LoginRequest;
import com.example.auth_spring_boot_debezium.dto.LoginResponse;
import com.example.auth_spring_boot_debezium.dto.UserRequest;
import com.example.auth_spring_boot_debezium.dto.UserResponse;
import com.example.auth_spring_boot_debezium.security.dto.CustomUserDetails;
import com.example.auth_spring_boot_debezium.security.util.JwtTokenProvider;
import com.example.auth_spring_boot_debezium.security.util.SecurityUtil;
import com.example.auth_spring_boot_debezium.service.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.security.core.Authentication;
import org.springframework.security.authentication.AuthenticationManager;


@Slf4j
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthRestController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@RequestBody LoginRequest loginRequest) {
        try {
            log.debug("Attempting to authenticate user: {}", loginRequest.username());
            
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.username(), loginRequest.password()));

            if (authentication.isAuthenticated()) {
                SecurityContextHolder.getContext().setAuthentication(authentication);

                CustomUserDetails customUserDetails = SecurityUtil.getCurrentUser();
                String token = jwtTokenProvider.generateToken(customUserDetails.getUsername());

                log.info("User {} authenticated successfully", loginRequest.username());
                
                return ApiResponse.success(HttpStatus.OK, "User Login Successfully",
                        LoginResponse.builder()
                                .token(token)
                                .expirationDate(jwtTokenProvider.getExpirationDate(token))
                                .tokenType(AuthConstants.TOKEN_TYPE_BEARER)
                                .build()
                );
            }

            return ApiResponse.failure(HttpStatus.UNAUTHORIZED, "Invalid username or password", null);
        } catch (Exception e) {
            log.error("Authentication failed for user {}: {}", loginRequest.username(), e.getMessage());
            return ApiResponse.failure(HttpStatus.UNAUTHORIZED, "Bad credentials", null);
        }
    }
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponse>> register(@RequestBody UserRequest userRequest) {


        UserResponse userResponse = userService.createUser(userRequest);
        if (Objects.nonNull(userResponse)) {
            return ApiResponse.success(HttpStatus.CREATED, "Registration successful!", userResponse);
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
    }
}