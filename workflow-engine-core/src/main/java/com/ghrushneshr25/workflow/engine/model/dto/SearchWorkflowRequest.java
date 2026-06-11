package com.ghrushneshr25.workflow.engine.model.dto;

import java.time.Instant;
import java.util.List;

import com.ghrushneshr25.workflow.engine.model.enums.SortOrder;
import com.ghrushneshr25.workflow.engine.model.enums.WorkflowSortField;

public record SearchWorkflowRequest(
                String name,
                String status,

                Instant createdAfter,
                Instant createdBefore,

                Instant updatedAfter,
                Instant updatedBefore,

                List<WorkflowSortField> sortBy,
                List<SortOrder> sortOrder,

                Integer page,
                Integer size) {
}