package com.ghrushneshr25.workflow.engine.repository.query;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class QueryBuilder {

    private final String baseQuery;

    private final List<FilterCriteria> filters = new ArrayList<>();

    private final List<SortField> sortFields = new ArrayList<>();

    private Pagination pagination;

    public QueryBuilder(
            String baseQuery) {

        this.baseQuery = baseQuery;
    }

    public QueryBuilder addFilter(
            FilterCriteria filter) {

        if (filter != null &&
                filter.value() != null) {

            filters.add(filter);
        }

        return this;
    }

    public QueryBuilder addSort(
            SortField sortField) {

        if (sortField != null) {
            sortFields.add(sortField);
        }

        return this;
    }

    public QueryBuilder paginate(
            Pagination pagination) {

        this.pagination = pagination;
        return this;
    }

    public String build() {

        StringBuilder sql = new StringBuilder(baseQuery);

        if (!filters.isEmpty()) {

            sql.append(" WHERE ");

            sql.append(
                    filters.stream()
                            .map(FilterCriteria::condition)
                            .collect(
                                    Collectors.joining(
                                            " AND ")));
        }

        if (!sortFields.isEmpty()) {

            sql.append(" ORDER BY ");

            sql.append(
                    sortFields.stream()
                            .map(sort -> sort.column()
                                    + " "
                                    + sort.direction())
                            .collect(
                                    java.util.stream.Collectors.joining(
                                            ", ")));
        }

        if (pagination != null) {

            sql.append(" LIMIT ? OFFSET ?");
        }

        return sql.toString();
    }

    public Object[] params() {

        List<Object> params = new ArrayList<>();

        filters.forEach(
                filter -> params.add(
                        filter.value()));

        if (pagination != null) {

            params.add(
                    pagination.size());

            params.add(
                    pagination.page()
                            * pagination.size());
        }

        return params.toArray();
    }
}