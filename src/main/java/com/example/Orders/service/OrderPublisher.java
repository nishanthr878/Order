package com.example.Orders.service;

import com.example.Orders.events.OrderCreated;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderPublisher {
    private final KafkaTemplate<String, OrderCreated> template;
    private final String topic;

    public OrderPublisher(KafkaTemplate<String, OrderCreated> template,
                          @Value("${app.topics.orders}") String topic) {
        this.template =template;
        this.topic =topic;
    }

    public void publish(OrderCreated event) {
        template.send(topic, event.orderId(), event);
    }
}
