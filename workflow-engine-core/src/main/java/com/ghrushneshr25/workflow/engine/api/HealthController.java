package com.ghrushneshr25.workflow.engine.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ghrushneshr25.workflow.engine.repository.HealthRepository;

import lombok.RequiredArgsConstructor;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class HealthController {

    private final HealthRepository repository;

    @GetMapping("/api/v1/health")
    public Map<String, String> health() {

        return Map.of(
                "status",
                "UP");
    }

    @GetMapping("/api/v1/db-health")
    public Map<String, Integer> getMethodName() {
        return Map.of("db", repository.databaseHealthCheck());
    }

}