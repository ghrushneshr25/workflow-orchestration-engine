package com.ghrushneshr25.workflow.engine.repository;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.ghrushneshr25.workflow.engine.model.dto.TaskResponse;
import com.ghrushneshr25.workflow.engine.model.enums.TaskType;

@Repository
@RequiredArgsConstructor
public class WorkflowTaskRepository {
    private final JdbcTemplate jdbcTemplate;

    public void createTask(
            UUID id,
            UUID workflowId,
            String taskName,
            String taskType,
            Integer sequenceNumber,
            String status) {

        jdbcTemplate.update(
                """
                        INSERT INTO workflow_tasks(
                            id,
                            workflow_id,
                            name,
                            type,
                            sequence_number,
                            status,
                            created_at,
                            updated_at
                        )
                        VALUES (?, ?, ?,?, ?, ?, NOW(), NOW())
                        """,
                id,
                workflowId,
                taskName,
                taskType,
                sequenceNumber,
                status);
    }

    public List<TaskResponse> findByWorkflowId(
            UUID workflowId) {

        return jdbcTemplate.query(
                """
                        SELECT
                            id,
                            name,
                            sequence_number,
                            status,
                            type
                        FROM workflow_tasks
                        WHERE workflow_id = ?
                        ORDER BY sequence_number
                        """,
                (rs, rowNum) -> new TaskResponse(
                        UUID.fromString(
                                rs.getString("id")),
                        rs.getString("name"),
                        TaskType.valueOf(rs.getString("type")),
                        rs.getInt(
                                "sequence_number"),
                        rs.getString(
                                "status")),
                workflowId);
    }
}
