package com.ecommerce.order.service;

import lombok.RequiredArgsConstructor;
import com.ecommerce.order.model.Order;
import com.ecommerce.order.model.OrderCreatedEvent;
import com.ecommerce.order.repository.OrderRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    private static final String TOPIC = "order-created";

    public Order placeOrder(Long userId, String productId, int quantity) {

        Order order = Order.builder()
                .userId(userId)
                .productId(productId)
                .quantity(quantity)
                .status("CREATED")
                .build();

        Order savedOrder = orderRepository.save(order);

        OrderCreatedEvent event =
                new OrderCreatedEvent(
                        savedOrder.getId(),
                        userId,
                        productId,
                        quantity
                );

        kafkaTemplate.send(TOPIC, event);

        return savedOrder;
    }
}

