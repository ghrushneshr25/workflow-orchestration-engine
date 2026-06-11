package com.ghrushneshr25.workflow.engine.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class HealthRepository {
    private final JdbcTemplate jdbcTemplate;

    public Integer databaseHealthCheck() {
        return jdbcTemplate.queryForObject(
                "SELECT 1",
                Integer.class);
    }
}
