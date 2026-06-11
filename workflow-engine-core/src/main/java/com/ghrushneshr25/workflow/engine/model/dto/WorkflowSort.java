package com.ghrushneshr25.workflow.engine.model.dto;

import com.ghrushneshr25.workflow.engine.model.enums.SortOrder;
import com.ghrushneshr25.workflow.engine.model.enums.WorkflowSortField;

public record WorkflowSort(
        WorkflowSortField field,
        SortOrder order) {
}