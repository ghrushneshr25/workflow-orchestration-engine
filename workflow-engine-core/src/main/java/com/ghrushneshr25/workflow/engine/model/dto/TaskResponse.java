package com.ghrushneshr25.workflow.engine.model.dto;

import java.util.UUID;

import com.ghrushneshr25.workflow.engine.model.enums.TaskType;

public record TaskResponse(
                UUID id,
                String name,
                TaskType type,
                Integer sequence,
                String status) {
}