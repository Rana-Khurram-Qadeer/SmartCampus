package com.sc.smartcampus.controller;

import com.sc.smartcampus.security.SystemJwtProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final SystemJwtProvider systemJwtProvider;

    public AuthController(SystemJwtProvider systemJwtProvider) {
        this.systemJwtProvider = systemJwtProvider;
    }

    @GetMapping("/generate-token")
    public String generateToken() {
        return systemJwtProvider.generateToken();
    }
}
