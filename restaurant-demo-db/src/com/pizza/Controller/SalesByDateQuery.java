package com.pizza.Controller;

import java.util.ArrayList;
import java.util.List;

public class  SalesByDateQuery extends AbstractSalesQuery {
    private String date;

    public SalesByDateQuery(String date) {
        this.date = date;
    }

    @Override
    protected String getSql() {
        return "select sum(amount) from pizza_order where DATE(created_time) = ?";
    }//具体的 SQL 语句，根据日期查询销售总额

    @Override
    protected List<Object> getParams() {
        List<Object> params = new ArrayList<>();
        params.add(date);
        return params;
    }
}
