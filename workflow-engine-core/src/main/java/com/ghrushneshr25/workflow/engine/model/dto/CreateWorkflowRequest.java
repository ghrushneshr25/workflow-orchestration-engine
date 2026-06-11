package com.ghrushneshr25.workflow.engine.model.dto;

import java.util.List;

public record CreateWorkflowRequest(
                String name,
                List<TaskRequest> tasks) {
}