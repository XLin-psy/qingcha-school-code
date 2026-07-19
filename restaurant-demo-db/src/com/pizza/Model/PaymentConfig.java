package com.pizza.Model;

import java.io.Serializable;
import java.math.BigDecimal;

public class PaymentConfig implements Cloneable, Serializable {//实现clone接口，调用了 super.clone() 方法，无复杂对象引用，浅克隆
    private BigDecimal discount;
    private Object[] payer;
    private BigDecimal balance;

    public PaymentConfig(BigDecimal discount, Object[] payer, BigDecimal balance) {
        this.discount = discount;
        this.payer = payer;
        this.balance = balance;
    }

    public BigDecimal getDiscount() {
        return discount;
    }

    public void setDiscount(BigDecimal discount) {
        this.discount = discount;
    }

    public Object[] getPayer() {
        return payer;
    }

    public void setPayer(Object[] payer) {
        this.payer = payer;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    @Override
    public PaymentConfig clone() {
        try {
            return (PaymentConfig) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
