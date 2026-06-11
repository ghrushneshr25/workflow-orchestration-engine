package com.ghrushneshr25.workflow.engine.model.dto;

import java.util.UUID;

public record CreateWorkflowResponse(
        UUID id,
        String status) {
}