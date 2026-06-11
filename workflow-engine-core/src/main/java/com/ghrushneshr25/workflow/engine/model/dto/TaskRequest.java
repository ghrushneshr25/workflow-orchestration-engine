package com.ghrushneshr25.workflow.engine.model.dto;

import com.ghrushneshr25.workflow.engine.model.enums.TaskType;

public record TaskRequest(
        String name,
        TaskType type) {
}