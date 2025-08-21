package com.example.Orders.controller;

import com.example.Orders.events.OrderCreated;
import com.example.Orders.service.OrderPublisher;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderPublisher publisher;

    public OrderController(OrderPublisher publisher) {
        this.publisher = publisher;
    }

    @PostMapping
    public String create(@Valid @RequestBody OrderCreated cmd) {
        System.out.println(cmd);
        publisher.publish(cmd);
        return "accepted" + cmd.orderId();
    }
}
