package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Model UserLoginRequest cho việc đăng nhập
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserLoginRequest {
    
    private String username;
    private String password;
    private boolean rememberMe;
    
    /**
     * Constructor cơ bản
     */
    public UserLoginRequest(String username, String password) {
        this.username = username;
        this.password = password;
        this.rememberMe = false;
    }
}