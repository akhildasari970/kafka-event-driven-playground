package com.akhil.playground.oneToOne.dto;

public class Order {

    private int orderId;
    private String orderType;

    public Order(int orderId, String orderType) {
        this.orderId = orderId;
        this.orderType = orderType;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", orderType='" + orderType + '\'' +
                '}';
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public String getOrderType() {
        return orderType;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }
}
