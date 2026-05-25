package com.rikkeistore.service;

import com.rikkeistore.dto.CheckoutRequest;
import com.rikkeistore.model.Order;
import java.util.concurrent.atomic.AtomicLong;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    private final AtomicLong sequence = new AtomicLong(1);

    public Order initializeOrder(CheckoutRequest request) {
        Order order = new Order(
                sequence.getAndIncrement(),
                request.orderCode(),
                request.amount(),
                "PENDING"
        );

        log.info("Order {} initialized with status {}", order.getOrderCode(), order.getStatus());
        return order;
    }
}
