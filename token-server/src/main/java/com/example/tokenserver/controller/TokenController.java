package com.example.tokenserver.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/api/tokens")
public class TokenController {

    @GetMapping("/user-info")
    public ResponseEntity<Map<String, Object>> getUserInfo(@AuthenticationPrincipal Jwt jwt) {
        return ResponseEntity.ok(Map.of(
            "user_name", jwt.getClaimAsString("preferred_username"),
            "email", jwt.getClaimAsString("email"),
            "roles", jwt.getClaimAsStringList("roles"),
            "token_expires_at", Objects.requireNonNull(jwt.getExpiresAt())
        ));
    }

    @GetMapping("/validate")
    public ResponseEntity<Map<String, Boolean>> validateToken() {
        // If we reach here, the token is already validated by Spring Security
        return ResponseEntity.ok(Map.of("valid", true));
    }
}
