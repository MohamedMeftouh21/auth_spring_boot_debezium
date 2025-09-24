package com.example.auth_spring_boot_debezium.security.dto;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.io.Serial;
import java.util.Collection;

@Setter
@Getter
@EqualsAndHashCode(callSuper = true)
public class CustomUserDetails extends User {

    @Serial
    private static final long serialVersionUID = 1L;

    private Long userId;
    private String email;

    public CustomUserDetails(String username, String password,
                             Collection<? extends GrantedAuthority> authorities,
                             Long userId, String email) {
        super(username, password, authorities);
        this.userId = userId;
        this.email = email;
    }

}