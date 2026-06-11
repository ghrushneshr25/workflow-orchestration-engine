package com.ghrushneshr25.workflow.engine.repository.query;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class QueryExecutor {

    private final JdbcTemplate jdbcTemplate;

    public <T> List<T> search(
            QueryBuilder queryBuilder,
            List<FilterCriteria> filters,
            List<SortField> sorts,
            Pagination pagination,
            RowMapper<T> rowMapper) {

        filters.forEach(
                queryBuilder::addFilter);

        sorts.forEach(
                queryBuilder::addSort);

        queryBuilder.paginate(
                pagination);

        return jdbcTemplate.query(
                queryBuilder.build(),
                rowMapper,
                queryBuilder.params());
    }

    public Long count(
            QueryBuilder queryBuilder,
            List<FilterCriteria> filters) {

        filters.forEach(
                queryBuilder::addFilter);

        return jdbcTemplate.queryForObject(
                queryBuilder.build(),
                Long.class,
                queryBuilder.params());
    }
}