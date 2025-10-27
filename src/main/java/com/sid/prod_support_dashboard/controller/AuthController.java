package com.sid.prod_support_dashboard.controller;

import com.sid.prod_support_dashboard.security.JwtUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    private final JwtUtil jwtUtil;

    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> user) {
        logger.info("Received login request: {}", user);

        String username = user.get("username");
        String password = user.get("password");

        logger.debug("Username: {}, Password: {}", username, password);

        // Demo logic: username == password accepted
        if (username != null && username.equals(password)) {
            logger.info("Login success for user: {}", username);
            String token = jwtUtil.generateToken(username);
            return ResponseEntity.ok(Map.of("token", token));
        }
        logger.warn("Login failed for user: {}", username);
        return ResponseEntity.status(401).body("Invalid credentials");
    }
}
