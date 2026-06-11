package com.ghrushneshr25.workflow.engine.api;

import com.ghrushneshr25.workflow.engine.security.jwt.JwtTokenService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final JwtTokenService jwtTokenService;

    @GetMapping("/api/v1/auth/token")
    public Map<String, String> token() {

        String token = jwtTokenService.generateToken(
                "ghrushnesh",
                List.of(
                        "workflow.read",
                        "workflow.submit"));

        return Map.of(
                "token",
                token);
    }
}