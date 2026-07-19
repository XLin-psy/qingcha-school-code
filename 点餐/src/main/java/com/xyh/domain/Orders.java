package com.xyh.domain;

public class Orders {

    private Long id;

    private Long dishId;

    private Double total;

    private String isSettled;

    private String paymentTime;

    private String orderTime;


    public Orders() {
    }

    public Orders(Long id, Long dishId, Double total, String isSettled, String paymentTime, String orderTime) {
        this.id = id;
        this.dishId = dishId;
        this.total = total;
        this.isSettled = isSettled;
        this.paymentTime = paymentTime;
        this.orderTime = orderTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getDishId() {
        return dishId;
    }

    public void setDishId(Long dishId) {
        this.dishId = dishId;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public String getIsSettled() {
        return isSettled;
    }

    public void setIsSettled(String isSettled) {
        this.isSettled = isSettled;
    }

    public String getPaymentTime() {
        return paymentTime;
    }

    public void setPaymentTime(String paymentTime) {
        this.paymentTime = paymentTime;
    }

    public String getOrderTime() {
        return orderTime;
    }

    public void setOrderTime(String orderTime) {
        this.orderTime = orderTime;
    }

}
