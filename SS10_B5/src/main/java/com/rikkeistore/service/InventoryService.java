package com.rikkeistore.service;

import com.rikkeistore.model.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {
    private static final Logger log = LoggerFactory.getLogger(InventoryService.class);

    public void deductStock(Order order) {
        log.info("Updating inventory for order {}", order.getOrderCode());
        throw new RuntimeException("Inventory Update Failed");
    }
}
