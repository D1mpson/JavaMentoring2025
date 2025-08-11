package com.game.codewars_and_other;

public class QueryBuilder {
    // Тут будуть StringBuilder для різних частин SQL
    // Які частини SQL тобі потрібні? (SELECT, FROM, WHERE...)

    private StringBuilder selectClause = new StringBuilder();
    private String fromClause = "";
    private StringBuilder whereClause = new StringBuilder();
    private String orderByClause = "";
    private String limitClause = "";

    public QueryBuilder select(String... columns) {
        selectClause.append("SELECT ");
        for (int i = 0; i < columns.length; i++) {
            selectClause.append(columns[i]);
            if (i < columns.length - 1) {
                selectClause.append(", ");
            }
        }
        return this;
    }

    public QueryBuilder from(String table) {
        fromClause = "FROM " + table;
        return this;
    }

    public QueryBuilder where(String condition) {
        if (whereClause.length() == 0) {
            whereClause.append(" WHERE ").append(condition);
        } else {
            whereClause.append(" AND ").append(condition);
        }
        return this;
    }

    public QueryBuilder orderBy(String column) {
        orderByClause = " ORDER BY " + column;
        return this;
    }

    public QueryBuilder limit(int count) {
        limitClause = " LIMIT " + count;
        return this;
    }


    public String build() {
        StringBuilder sql = new StringBuilder();
        sql.append(selectClause);

        if (!fromClause.isEmpty()) {
            sql.append(" ").append(fromClause);
        }

        if (whereClause.length() > 0) {
            sql.append(whereClause);
        }

        if (!orderByClause.isEmpty()) {
            sql.append(orderByClause);
        }

        if (!limitClause.isEmpty()) {
            sql.append(limitClause);
        }

        return sql.toString().trim();
    }
}
