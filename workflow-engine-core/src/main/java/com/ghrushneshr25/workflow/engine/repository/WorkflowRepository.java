package com.ghrushneshr25.workflow.engine.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.ghrushneshr25.workflow.engine.model.dto.TaskResponse;
import com.ghrushneshr25.workflow.engine.model.dto.WorkflowDetailsResponse;
import com.ghrushneshr25.workflow.engine.model.dto.WorkflowResponse;
import com.ghrushneshr25.workflow.engine.model.enums.TaskType;
import com.ghrushneshr25.workflow.engine.repository.query.FilterCriteria;
import com.ghrushneshr25.workflow.engine.repository.query.Pagination;
import com.ghrushneshr25.workflow.engine.repository.query.QueryBuilder;
import com.ghrushneshr25.workflow.engine.repository.query.QueryExecutor;
import com.ghrushneshr25.workflow.engine.repository.query.SortField;
import org.springframework.jdbc.core.RowMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class WorkflowRepository {

        private static final String WORKFLOW_SELECT_QUERY = """
                        SELECT
                            id,
                            name,
                            status
                        FROM workflows
                        """;

        private static final String WORKFLOW_COUNT_QUERY = """
                        SELECT COUNT(*)
                        FROM workflows
                        """;

        private final JdbcTemplate jdbcTemplate;
        private final QueryExecutor queryExecutor;

        public Long count(
                        List<FilterCriteria> filters) {

                return queryExecutor.count(
                                new QueryBuilder(WORKFLOW_COUNT_QUERY),
                                filters);
        }

        public List<WorkflowResponse> search(
                        List<FilterCriteria> filters,
                        List<SortField> sorts,
                        Pagination pagination) {

                return queryExecutor.search(
                                new QueryBuilder(WORKFLOW_SELECT_QUERY),
                                filters,
                                sorts,
                                pagination,
                                workflowRowMapper());
        }

        public void createWorkflow(
                        UUID id,
                        String name,
                        String status) {
                jdbcTemplate.update(
                                """
                                                INSERT INTO workflows(
                                                        id,
                                                        name,
                                                        status,
                                                        created_at,
                                                        updated_at
                                                )
                                                VALUES (?, ?, ?, NOW(), NOW())
                                                """,
                                id,
                                name,
                                status);
        }

        public Optional<WorkflowResponse> findById(
                        UUID id) {

                return jdbcTemplate.query(
                                WORKFLOW_SELECT_QUERY +
                                                " WHERE id = ?",
                                workflowRowMapper(),
                                id)
                                .stream()
                                .findFirst();
        }

        public Optional<WorkflowDetailsResponse> getByIdDetailed(
                        UUID workflowId) {

                List<Map<String, Object>> rows = jdbcTemplate.queryForList(
                                """
                                                SELECT
                                                    w.id AS workflow_id,
                                                    w.name AS workflow_name,
                                                    w.status AS workflow_status,

                                                    t.id AS task_id,
                                                    t.name AS task_name,
                                                    t.type AS task_type,
                                                    t.sequence_number,
                                                    t.status AS task_status

                                                FROM workflows w
                                                LEFT JOIN workflow_tasks t
                                                       ON t.workflow_id = w.id

                                                WHERE w.id = ?

                                                ORDER BY t.sequence_number
                                                """,
                                workflowId);

                if (rows.isEmpty()) {
                        return Optional.empty();
                }

                Map<String, Object> first = rows.getFirst();

                List<TaskResponse> tasks = new ArrayList<>();

                for (Map<String, Object> row : rows) {

                        if (row.get("task_id") == null) {
                                continue;
                        }

                        tasks.add(
                                        new TaskResponse(
                                                        UUID.fromString(
                                                                        row.get("task_id")
                                                                                        .toString()),

                                                        row.get("task_name")
                                                                        .toString(),
                                                        TaskType.valueOf(
                                                                        row.get("task_type")
                                                                                        .toString()
                                                                                        .toUpperCase()),

                                                        ((Number) row.get(
                                                                        "sequence_number"))
                                                                        .intValue(),

                                                        row.get("task_status")
                                                                        .toString()));
                }

                return Optional.of(
                                new WorkflowDetailsResponse(
                                                UUID.fromString(
                                                                first.get(
                                                                                "workflow_id")
                                                                                .toString()),

                                                first.get(
                                                                "workflow_name")
                                                                .toString(),

                                                first.get(
                                                                "workflow_status")
                                                                .toString(),

                                                tasks));
        }

        private RowMapper<WorkflowResponse> workflowRowMapper() {

                return (rs, rowNum) -> new WorkflowResponse(
                                UUID.fromString(
                                                rs.getString("id")),
                                rs.getString("name"),
                                rs.getString("status"));
        }
}