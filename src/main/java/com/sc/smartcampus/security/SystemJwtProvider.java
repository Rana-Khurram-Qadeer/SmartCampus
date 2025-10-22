package com.sc.smartcampus.security;

import org.springframework.stereotype.Component;

@Component
public class SystemJwtProvider {

    private final JwtUtil jwtUtil;

    public SystemJwtProvider(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    public String generateToken() {
        return jwtUtil.generateToken("system-user");
    }
}
