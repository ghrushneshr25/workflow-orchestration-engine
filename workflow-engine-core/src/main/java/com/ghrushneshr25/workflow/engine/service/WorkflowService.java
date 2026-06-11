package com.ghrushneshr25.workflow.engine.service;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ghrushneshr25.workflow.engine.model.dto.CreateWorkflowRequest;
import com.ghrushneshr25.workflow.engine.model.dto.CreateWorkflowResponse;
import com.ghrushneshr25.workflow.engine.model.dto.SearchWorkflowRequest;
import com.ghrushneshr25.workflow.engine.model.dto.SearchWorkflowResponse;
import com.ghrushneshr25.workflow.engine.model.dto.TaskRequest;
import com.ghrushneshr25.workflow.engine.model.dto.WorkflowDetailsResponse;
import com.ghrushneshr25.workflow.engine.model.dto.WorkflowResponse;
import com.ghrushneshr25.workflow.engine.model.enums.SortOrder;
import com.ghrushneshr25.workflow.engine.model.enums.TaskStatus;
import com.ghrushneshr25.workflow.engine.model.enums.WorkflowStatus;
import com.ghrushneshr25.workflow.engine.repository.WorkflowRepository;
import com.ghrushneshr25.workflow.engine.repository.WorkflowTaskRepository;
import com.ghrushneshr25.workflow.engine.repository.query.FilterCriteria;
import com.ghrushneshr25.workflow.engine.repository.query.Pagination;
import com.ghrushneshr25.workflow.engine.repository.query.SortField;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WorkflowService {

        private static final Integer DEFAULT_PAGE = 0;
        private static final Integer DEFAULT_SIZE = 20;
        private static final Integer MAX_SIZE = 100;

        private final WorkflowRepository workflowRepository;

        private final WorkflowTaskRepository workflowTaskRepository;

        @Transactional
        public CreateWorkflowResponse createWorkflow(
                        CreateWorkflowRequest request) {

                if (request.tasks() == null ||
                                request.tasks().isEmpty()) {

                        throw new IllegalArgumentException(
                                        "Workflow must contain tasks");
                }

                UUID id = UUID.randomUUID();

                workflowRepository.createWorkflow(
                                id,
                                request.name(),
                                WorkflowStatus.PENDING.name());

                int sequence = 1;

                for (TaskRequest task : request.tasks()) {

                        workflowTaskRepository.createTask(
                                        UUID.randomUUID(),
                                        id,
                                        task.name(),
                                        task.type().name(),
                                        sequence++,
                                        TaskStatus.PENDING.name());
                }

                return new CreateWorkflowResponse(
                                id,
                                WorkflowStatus.PENDING.name());
        }

        public Optional<WorkflowDetailsResponse> getWorkflow(
                        UUID id) {

                return workflowRepository.getByIdDetailed(
                                id);
        }

        public SearchWorkflowResponse search(
                        SearchWorkflowRequest request) {

                List<FilterCriteria> filters = buildFilters(request);

                List<SortField> sorts = buildSorts(request);

                Pagination pagination = buildPagination(request);

                Long total = workflowRepository.count(
                                filters);

                List<WorkflowResponse> workflows = workflowRepository.search(
                                filters,
                                sorts,
                                pagination);

                int totalPages = (int) Math.ceil(
                                (double) total /
                                                pagination.size());

                return new SearchWorkflowResponse(
                                workflows,
                                pagination.page(),
                                pagination.size(),
                                total,
                                totalPages);
        }

        private List<FilterCriteria> buildFilters(
                        SearchWorkflowRequest request) {

                List<FilterCriteria> filters = new ArrayList<>();

                filters.add(
                                new FilterCriteria(
                                                "name ILIKE ?",
                                                request.name() == null
                                                                ? null
                                                                : "%" + request.name() + "%"));

                filters.add(
                                new FilterCriteria(
                                                "status = ?",
                                                request.status()));

                filters.add(
                                new FilterCriteria(
                                                "created_at >= ?",
                                                request.createdAfter() == null
                                                                ? null
                                                                : Timestamp.from(
                                                                                request.createdAfter())));

                filters.add(
                                new FilterCriteria(
                                                "created_at <= ?",
                                                request.createdBefore() == null
                                                                ? null
                                                                : Timestamp.from(
                                                                                request.createdBefore())));

                filters.add(
                                new FilterCriteria(
                                                "updated_at >= ?",
                                                request.updatedAfter() == null
                                                                ? null
                                                                : Timestamp.from(
                                                                                request.updatedAfter())));

                filters.add(
                                new FilterCriteria(
                                                "updated_at <= ?",
                                                request.updatedBefore() == null
                                                                ? null
                                                                : Timestamp.from(
                                                                                request.updatedBefore())));

                return filters;
        }

        private List<SortField> buildSorts(
                        SearchWorkflowRequest request) {

                List<SortField> sorts = new ArrayList<>();

                if (request.sortBy() == null ||
                                request.sortBy().isEmpty()) {

                        sorts.add(
                                        new SortField(
                                                        "updated_at",
                                                        "DESC"));

                        return sorts;
                }

                for (int index = 0; index < request.sortBy().size(); index++) {

                        SortOrder order = SortOrder.ASC;

                        if (request.sortOrder() != null &&
                                        request.sortOrder().size() > index) {

                                order = request.sortOrder()
                                                .get(index);
                        }

                        switch (request.sortBy()
                                        .get(index)) {

                                case CREATED_AT ->
                                        sorts.add(
                                                        new SortField(
                                                                        "created_at",
                                                                        order.name()));

                                case UPDATED_AT ->
                                        sorts.add(
                                                        new SortField(
                                                                        "updated_at",
                                                                        order.name()));
                        }
                }

                return sorts;
        }

        private Pagination buildPagination(
                        SearchWorkflowRequest request) {

                int page = request.page() == null
                                ? DEFAULT_PAGE
                                : request.page();

                int size = request.size() == null
                                ? DEFAULT_SIZE
                                : request.size();

                size = Math.min(
                                size,
                                MAX_SIZE);

                return new Pagination(
                                page,
                                size);
        }
}