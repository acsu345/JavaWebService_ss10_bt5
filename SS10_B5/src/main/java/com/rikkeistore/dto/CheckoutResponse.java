package com.rikkeistore.dto;

import com.rikkeistore.model.Order;

public record CheckoutResponse(Long id, String orderCode, Double totalAmount, String status) {

    public static CheckoutResponse from(Order order) {
        return new CheckoutResponse(
                order.getId(),
                order.getOrderCode(),
                order.getTotalAmount(),
                order.getStatus()
        );
    }
}
