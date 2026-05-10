package com.akhil.playground.oneToOne.dto;

import java.util.UUID;

public class Payment {
private UUID paymentId;
private int orderId;
private String orderType;

    public Payment(UUID paymentId, int orderId, String orderType) {
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.orderType = orderType;
    }

    @Override
    public String toString() {
        return "Payment{" +
                "paymentId=" + paymentId +
                ", orderId='" + orderId + '\'' +
                ", orderType='" + orderType + '\'' +
                '}';
    }

    public UUID getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(UUID paymentId) {
        this.paymentId = paymentId;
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
