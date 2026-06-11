package com.ghrushneshr25.workflow.engine.model.dto;

import java.util.List;

public record SearchWorkflowResponse(List<WorkflowResponse> content, Integer page, Integer size, Long totalElements,
        Integer totalPages) {

}
