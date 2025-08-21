package com.example.Orders.events;

import java.math.BigDecimal;

    public record OrderCreated(
            String orderId,
            String customerId,
            String sku,
            int quantity,
            BigDecimal amount
    ) {}

