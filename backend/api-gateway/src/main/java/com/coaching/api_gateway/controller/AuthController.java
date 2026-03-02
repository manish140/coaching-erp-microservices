package com.coaching.api_gateway.controller;

import com.coaching.api_gateway.security.JwtUtil;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtUtil jwtUtil;

    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password) {

        // Admin credentials
        if ("admin".equals(username) && "admin".equals(password)) {
            return jwtUtil.generateToken("admin");
        }

        // User credentials
        if ("user".equals(username) && "user".equals(password)) {
            return jwtUtil.generateToken("user");
        }

        throw new RuntimeException("Invalid Credentials");
    }
}