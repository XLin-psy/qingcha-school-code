package com.pizza.Controller;

import com.pizza.util.DbUtils;

import java.util.List;

public abstract class AbstractSalesQuery {
    public final double execute() {//模板方法，执行顺序固定，不能被子类修改
        String sql = getSql();
        List<Object> params = getParams();
        Object result = DbUtils.querySingleValue(sql, params);
        return result == null ? 0.0 : ((Number) result).doubleValue();
    }

    protected abstract String getSql();//声明方法，由子类实现
    protected abstract List<Object> getParams();
}
