package com.ghrushneshr25.workflow.engine.repository.query;

public record FilterCriteria(
        String condition,
        Object value) {
}