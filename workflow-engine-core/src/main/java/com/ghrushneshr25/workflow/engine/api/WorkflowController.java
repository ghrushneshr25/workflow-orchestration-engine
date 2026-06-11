package com.ghrushneshr25.workflow.engine.api;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ghrushneshr25.workflow.engine.model.dto.CreateWorkflowRequest;
import com.ghrushneshr25.workflow.engine.model.dto.CreateWorkflowResponse;
import com.ghrushneshr25.workflow.engine.model.dto.SearchWorkflowRequest;
import com.ghrushneshr25.workflow.engine.model.dto.SearchWorkflowResponse;
import com.ghrushneshr25.workflow.engine.model.dto.WorkflowDetailsResponse;
import com.ghrushneshr25.workflow.engine.model.dto.WorkflowResponse;
import com.ghrushneshr25.workflow.engine.model.dto.WorkflowSort;
import com.ghrushneshr25.workflow.engine.model.enums.SortOrder;
import com.ghrushneshr25.workflow.engine.model.enums.WorkflowSortField;
import com.ghrushneshr25.workflow.engine.service.WorkflowService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class WorkflowController {

    private final WorkflowService workflowService;

    @PostMapping("/api/v1/workflows")
    public CreateWorkflowResponse createWorkflow(
            @RequestBody CreateWorkflowRequest request) {

        return workflowService.createWorkflow(request);
    }

    @GetMapping("/api/v1/workflows")
    public SearchWorkflowResponse searchWorkflows(

            @RequestParam(required = false) String name,

            @RequestParam(required = false) String status,

            @RequestParam(required = false) Instant createdAfter,

            @RequestParam(required = false) Instant createdBefore,

            @RequestParam(required = false) Instant updatedAfter,

            @RequestParam(required = false) Instant updatedBefore,

            @RequestParam(required = false) List<WorkflowSortField> sortBy,

            @RequestParam(required = false) List<SortOrder> sortOrder,

            @RequestParam(required = false) Integer page,

            @RequestParam(required = false) Integer size) {

        return workflowService.search(
                new SearchWorkflowRequest(
                        name,
                        status,
                        createdAfter,
                        createdBefore,
                        updatedAfter,
                        updatedBefore,
                        sortBy,
                        sortOrder,
                        page,
                        size));
    }

    @GetMapping("/api/v1/workflows/{id}")
    public ResponseEntity<WorkflowDetailsResponse> getWorkflow(
            @PathVariable UUID id) {

        return workflowService
                .getWorkflow(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}