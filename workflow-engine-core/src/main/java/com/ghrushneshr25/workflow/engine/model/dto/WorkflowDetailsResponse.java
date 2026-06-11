package com.ghrushneshr25.workflow.engine.model.dto;

import java.util.List;
import java.util.UUID;

public record WorkflowDetailsResponse(
        UUID id,
        String name,
        String status,
        List<TaskResponse> tasks) {
}
