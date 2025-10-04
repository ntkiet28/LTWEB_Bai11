package com.example.demo.controller;

import com.example.demo.dto.JwtAuthenticationRequest;
import com.example.demo.dto.JwtAuthenticationResponse;
import com.example.demo.jwt.JwtTokenUtil;
import com.example.demo.service.UserServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

/**
 * Controller cho JWT Authentication API
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class JwtAuthenticationController {

    private final AuthenticationManager authenticationManager;
    private final UserServiceImpl userDetailsService;
    private final JwtTokenUtil jwtTokenUtil;

    /**
     * API endpoint để authenticate và nhận JWT token
     */
    @PostMapping("/login")
    public ResponseEntity<JwtAuthenticationResponse> login(
            @RequestBody JwtAuthenticationRequest request
    ) {
        try {
            // Authenticate user credentials
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getUsername(),
                            request.getPassword()
                    )
            );

            // Load user details
            UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());
            
            // Generate JWT token
            String jwtToken = jwtTokenUtil.generateToken(userDetails);
            
            // Extract role
            String role = userDetails.getAuthorities().iterator().next().getAuthority();

            return ResponseEntity.ok(JwtAuthenticationResponse.builder()
                    .token(jwtToken)
                    .username(userDetails.getUsername())
                    .role(role)
                    .message("Authentication successful")
                    .build());

        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(JwtAuthenticationResponse.builder()
                            .message("Invalid username or password")
                            .build());
        }
    }

    /**
     * API endpoint để validate JWT token
     */
    @PostMapping("/validate")
    public ResponseEntity<JwtAuthenticationResponse> validateToken(
            @RequestHeader("Authorization") String authorizationHeader
    ) {
        try {
            if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
                String token = authorizationHeader.substring(7);
                
                if (jwtTokenUtil.isTokenValid(token)) {
                    String username = jwtTokenUtil.extractUsername(token);
                    UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                    String role = userDetails.getAuthorities().iterator().next().getAuthority();
                    
                    return ResponseEntity.ok(JwtAuthenticationResponse.builder()
                            .username(username)
                            .role(role)
                            .message("Token is valid")
                            .build());
                }
            }
            
            return ResponseEntity.badRequest()
                    .body(JwtAuthenticationResponse.builder()
                            .message("Invalid token")
                            .build());
                            
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(JwtAuthenticationResponse.builder()
                            .message("Token validation failed")
                            .build());
        }
    }

    /**
     * API endpoint để lấy thông tin user từ JWT token
     */
    @GetMapping("/me")
    public ResponseEntity<JwtAuthenticationResponse> getCurrentUser(
            @RequestHeader("Authorization") String authorizationHeader
    ) {
        try {
            if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
                String token = authorizationHeader.substring(7);
                
                if (jwtTokenUtil.isTokenValid(token)) {
                    String username = jwtTokenUtil.extractUsername(token);
                    UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                    String role = userDetails.getAuthorities().iterator().next().getAuthority();
                    
                    return ResponseEntity.ok(JwtAuthenticationResponse.builder()
                            .username(username)
                            .role(role)
                            .message("User info retrieved successfully")
                            .build());
                }
            }
            
            return ResponseEntity.status(401)
                    .body(JwtAuthenticationResponse.builder()
                            .message("Unauthorized")
                            .build());
                            
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(JwtAuthenticationResponse.builder()
                            .message("Failed to get user info")
                            .build());
        }
    }
}