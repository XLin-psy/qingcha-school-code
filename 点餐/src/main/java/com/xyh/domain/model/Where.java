package com.xyh.domain.model;

import java.util.List;

public class Where {
    private StringBuilder sql;
    private List<Object> params;

    public Where(StringBuilder sql, List<Object> params) {
        this.sql = sql;
        this.params = params;
    }

    public String getSql() {
        String sql = this.sql.toString();
        if (sql.endsWith(",")) {
            sql = sql.substring(0, sql.length() - 1);
        }
        return sql;
    }

    public void setSql(StringBuilder sql) {
        this.sql = sql;
    }

    public List<Object> getParams() {
        return params;
    }

    public void setParams(List<Object> params) {
        this.params = params;
    }
}
