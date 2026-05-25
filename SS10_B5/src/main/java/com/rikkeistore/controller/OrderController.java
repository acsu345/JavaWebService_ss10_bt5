package com.rikkeistore.controller;

import com.rikkeistore.dto.CheckoutRequest;
import com.rikkeistore.dto.CheckoutResponse;
import com.rikkeistore.model.Order;
import com.rikkeistore.service.InventoryService;
import com.rikkeistore.service.OrderService;
import com.rikkeistore.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;
    private final PaymentService paymentService;
    private final InventoryService inventoryService;

    public OrderController(
            OrderService orderService,
            PaymentService paymentService,
            InventoryService inventoryService
    ) {
        this.orderService = orderService;
        this.paymentService = paymentService;
        this.inventoryService = inventoryService;
    }

    @PostMapping("/checkout")
    public ResponseEntity<CheckoutResponse> checkout(@RequestBody CheckoutRequest request) {
        Order order = orderService.initializeOrder(request);
        paymentService.processPayment(order);
        inventoryService.deductStock(order);

        order.markSuccess();
        return ResponseEntity.ok(CheckoutResponse.from(order));
    }
}
