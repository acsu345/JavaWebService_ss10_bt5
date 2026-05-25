package com.rikkeistore.service;

import com.rikkeistore.model.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    public void processPayment(Order order) {
        log.info("Payment processed for order {} with amount {}", order.getOrderCode(), order.getTotalAmount());
    }
}
