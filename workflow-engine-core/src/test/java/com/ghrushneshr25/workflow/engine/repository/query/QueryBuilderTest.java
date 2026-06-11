package com.ghrushneshr25.workflow.engine.repository.query;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.UUID;

import org.junit.jupiter.api.Test;

class QueryBuilderTest {

    @Test
    void shouldBuildBaseQuery() {

        QueryBuilder queryBuilder = new QueryBuilder(
                "SELECT * FROM workflows");

        assertEquals(
                "SELECT * FROM workflows",
                queryBuilder.build());
    }

    @Test
    void shouldBuildSingleFilter() {

        QueryBuilder queryBuilder = new QueryBuilder(
                "SELECT * FROM workflows");

        queryBuilder.addFilter(
                new FilterCriteria(
                        "status = ?",
                        "PENDING"));

        assertEquals(
                """
                        SELECT * FROM workflows WHERE status = ?
                        """.replaceAll("\\s+", " ").trim(),
                queryBuilder.build()
                        .replaceAll("\\s+", " ")
                        .trim());

        assertArrayEquals(
                new Object[] {
                        "PENDING"
                },
                queryBuilder.params());
    }

    @Test
    void shouldBuildMultipleFilters() {

        QueryBuilder queryBuilder = new QueryBuilder(
                "SELECT * FROM workflows");

        queryBuilder.addFilter(
                new FilterCriteria(
                        "status = ?",
                        "PENDING"));

        queryBuilder.addFilter(
                new FilterCriteria(
                        "name ILIKE ?",
                        "%payment%"));

        assertEquals(
                """
                        SELECT * FROM workflows
                        WHERE status = ?
                        AND name ILIKE ?
                        """.replaceAll("\\s+", " ").trim(),
                queryBuilder.build()
                        .replaceAll("\\s+", " ")
                        .trim());

        assertArrayEquals(
                new Object[] {
                        "PENDING",
                        "%payment%"
                },
                queryBuilder.params());
    }

    @Test
    void shouldIgnoreNullFilterValues() {

        QueryBuilder queryBuilder = new QueryBuilder(
                "SELECT * FROM workflows");

        queryBuilder.addFilter(
                new FilterCriteria(
                        "status = ?",
                        null));

        assertEquals(
                "SELECT * FROM workflows",
                queryBuilder.build());

        assertArrayEquals(
                new Object[] {},
                queryBuilder.params());
    }

    @Test
    void shouldBuildSingleSort() {

        QueryBuilder queryBuilder = new QueryBuilder(
                "SELECT * FROM workflows");

        queryBuilder.addSort(
                new SortField(
                        "created_at",
                        "DESC"));

        assertEquals(
                """
                        SELECT * FROM workflows
                        ORDER BY created_at DESC
                        """.replaceAll("\\s+", " ").trim(),
                queryBuilder.build()
                        .replaceAll("\\s+", " ")
                        .trim());
    }

    @Test
    void shouldBuildMultipleSorts() {

        QueryBuilder queryBuilder = new QueryBuilder(
                "SELECT * FROM workflows");

        queryBuilder.addSort(
                new SortField(
                        "updated_at",
                        "DESC"));

        queryBuilder.addSort(
                new SortField(
                        "created_at",
                        "ASC"));

        assertEquals(
                """
                        SELECT * FROM workflows
                        ORDER BY updated_at DESC, created_at ASC
                        """.replaceAll("\\s+", " ").trim(),
                queryBuilder.build()
                        .replaceAll("\\s+", " ")
                        .trim());
    }

    @Test
    void shouldBuildPagination() {

        QueryBuilder queryBuilder = new QueryBuilder(
                "SELECT * FROM workflows");

        queryBuilder.paginate(
                new Pagination(
                        2,
                        10));

        assertEquals(
                """
                        SELECT * FROM workflows
                        LIMIT ? OFFSET ?
                        """.replaceAll("\\s+", " ").trim(),
                queryBuilder.build()
                        .replaceAll("\\s+", " ")
                        .trim());

        assertArrayEquals(
                new Object[] {
                        10,
                        20
                },
                queryBuilder.params());
    }

    @Test
    void shouldBuildFiltersSortsAndPaginationTogether() {

        QueryBuilder queryBuilder = new QueryBuilder(
                "SELECT * FROM workflows");

        queryBuilder.addFilter(
                new FilterCriteria(
                        "status = ?",
                        "PENDING"));

        queryBuilder.addFilter(
                new FilterCriteria(
                        "name ILIKE ?",
                        "%payment%"));

        queryBuilder.addSort(
                new SortField(
                        "updated_at",
                        "DESC"));

        queryBuilder.paginate(
                new Pagination(
                        0,
                        20));

        assertEquals(
                """
                        SELECT * FROM workflows
                        WHERE status = ?
                        AND name ILIKE ?
                        ORDER BY updated_at DESC
                        LIMIT ? OFFSET ?
                        """.replaceAll("\\s+", " ").trim(),
                queryBuilder.build()
                        .replaceAll("\\s+", " ")
                        .trim());

        assertArrayEquals(
                new Object[] {
                        "PENDING",
                        "%payment%",
                        20,
                        0
                },
                queryBuilder.params());
    }

    @Test
    void shouldIgnoreNullSort() {

        QueryBuilder queryBuilder = new QueryBuilder(
                "SELECT * FROM workflows");

        queryBuilder.addSort(null);

        assertEquals(
                "SELECT * FROM workflows",
                queryBuilder.build());

        assertArrayEquals(
                new Object[] {},
                queryBuilder.params());
    }

    @Test
    void shouldHandleEmptyBuilder() {

        QueryBuilder queryBuilder = new QueryBuilder(
                "SELECT * FROM workflows");

        assertEquals(
                "SELECT * FROM workflows",
                queryBuilder.build());

        assertArrayEquals(
                new Object[] {},
                queryBuilder.params());
    }

    @Test
    void shouldIgnoreNullPagination() {

        QueryBuilder queryBuilder = new QueryBuilder(
                "SELECT * FROM workflows");

        queryBuilder.paginate(null);

        assertEquals(
                "SELECT * FROM workflows",
                queryBuilder.build());

        assertArrayEquals(
                new Object[] {},
                queryBuilder.params());
    }

    @Test
    void shouldIgnoreNullFilter() {

        QueryBuilder queryBuilder = new QueryBuilder(
                "SELECT * FROM workflows");

        queryBuilder.addFilter(null);

        assertEquals(
                "SELECT * FROM workflows",
                queryBuilder.build());

        assertArrayEquals(
                new Object[] {},
                queryBuilder.params());
    }
}