package com.rikkeistore.model;

public class Order {
    private Long id;
    private String orderCode;
    private Double totalAmount;
    private String status;

    public Order(Long id, String orderCode, Double totalAmount, String status) {
        this.id = id;
        this.orderCode = orderCode;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getOrderCode() {
        return orderCode;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void markSuccess() {
        this.status = "SUCCESS";
    }

    public void markFailed() {
        this.status = "FAILED";
    }
}
