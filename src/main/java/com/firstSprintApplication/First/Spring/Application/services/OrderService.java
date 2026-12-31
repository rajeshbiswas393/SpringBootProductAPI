package com.firstSprintApplication.First.Spring.Application.services;

import com.firstSprintApplication.First.Spring.Application.dtos.OrderRequest;
import com.firstSprintApplication.First.Spring.Application.utils.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    @Autowired
    private KafkaTemplate<String, OrderRequest> kafkaTemplate;

    public void processing(OrderRequest orderRequest) {
        kafkaTemplate.send(Constants.KAFKA_TOPIC_INVENTORY, orderRequest);
        System.out.println("Processing order request of Order: " + orderRequest.getOrderId());
        return;
    }
}
