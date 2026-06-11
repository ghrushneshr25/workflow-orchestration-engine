package com.ghrushneshr25.workflow.engine.model.dto;

import java.util.UUID;

public record WorkflowResponse(
                UUID id,
                String name,
                String status) {
}