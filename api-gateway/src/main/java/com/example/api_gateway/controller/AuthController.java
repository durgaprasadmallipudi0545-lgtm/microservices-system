package com.example.api_gateway.controller;

import com.example.api_gateway.security.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@Slf4j
public class AuthController {

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password) {
        log.info("inside login");
        // TEMP hardcoded (learning purpose)
        if (!"admin".equals(username) || !"admin".equals(password)) {
            throw new RuntimeException("Invalid credentials");
        }

        return JwtUtil.generateToken(username);
    }
}
