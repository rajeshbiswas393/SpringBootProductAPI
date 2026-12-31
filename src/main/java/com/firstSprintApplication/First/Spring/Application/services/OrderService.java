package com.firstSprintApplication.First.Spring.Application.services;

import com.firstSprintApplication.First.Spring.Application.dtos.OrderRequest;
import com.firstSprintApplication.First.Spring.Application.models.Order;
import com.firstSprintApplication.First.Spring.Application.models.User;
import com.firstSprintApplication.First.Spring.Application.repos.OrderRepository;
import com.firstSprintApplication.First.Spring.Application.repos.UserRepository;
import com.firstSprintApplication.First.Spring.Application.utils.Constants;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class OrderService {
    @Autowired
    private KafkaTemplate<String, OrderRequest> kafkaTemplate;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Transactional
    public Order processing(OrderRequest orderRequest) {


        // 1. Check whether order already exists
        String idempotencyKey = UUID.randomUUID().toString();
        Optional<Order> existingOrder =
                orderRepository.findByIdempotencyKey(idempotencyKey);

        if (existingOrder.isPresent()) {
            // Return previously created order
            return existingOrder.get();
        }

        // 2. Find user
        User user = userRepository.findById(orderRequest.getUserId())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        // 3. Create new order
        Order order = new Order();
        order.setIdempotencyKey(idempotencyKey);
        order.setStatus(String.valueOf(Constants.OrderStatus.PROCESSING));
        order.setUser(user);

        // 4. Save order
        Order newOrder =  orderRepository.save(order);

        if(newOrder.getId()!=0) {
            orderRequest.setOrderId(newOrder.getId());
            orderRequest.setIdempotencyKey(idempotencyKey);
            kafkaTemplate.send(Constants.KAFKA_TOPIC_INVENTORY, orderRequest);
            System.out.println("Processing order request of Order: " + orderRequest.getOrderId());
        }

        return newOrder;
    }

    @KafkaListener(topics = Constants.KAFKA_TOPIC_INVENTOTY_FAILED, groupId = "local-test-group")
    public void processingOrderFailure(OrderRequest orderRequest) throws InterruptedException {
        Optional<Order> existingOrder = orderRepository.findById(orderRequest.getOrderId());

        Order faildedOrder = existingOrder.get();

        faildedOrder.setStatus(orderRequest.getStatus());
        faildedOrder.setReasonOfFailure(orderRequest.getReasonOfFailure());
        orderRepository.save(faildedOrder);

        return;
    }

    @KafkaListener(topics = Constants.KAFKA_TOPIC_ORDER_SUCCESSFUL, groupId = "local-test-group")
    public void processingOrderSuccess(OrderRequest orderRequest) throws InterruptedException {
        Optional<Order> existingOrder = orderRepository.findById(orderRequest.getOrderId());

        Order successfulOrder = existingOrder.get();

        if(!successfulOrder.getStatus().equals(Constants.OrderStatus.SUCCESS.toString()))
        {
            successfulOrder.setStatus(orderRequest.getStatus());
            successfulOrder.setReasonOfFailure(orderRequest.getReasonOfFailure());
            orderRepository.save(successfulOrder);
            System.out.println("Order processing with id: "+successfulOrder.getId()+" is successfull");
        }
        return;
    }
}
