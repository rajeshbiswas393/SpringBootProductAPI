package com.firstSprintApplication.First.Spring.Application.services;

import com.firstSprintApplication.First.Spring.Application.dtos.OrderRequest;
import com.firstSprintApplication.First.Spring.Application.utils.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    @Autowired
    private KafkaTemplate<String, OrderRequest> kafkaTemplate;

    @KafkaListener(topics = Constants.KAFKA_TOPIC_INVENTORY, groupId = "local-test-group")
    public void processing(OrderRequest orderRequest) throws InterruptedException {

        System.out.println("Processing Inventory service for order: " + orderRequest.getOrderId()+" Topic: "+Constants.KAFKA_TOPIC_INVENTORY);

        Thread.sleep(5000);

        kafkaTemplate.send(Constants.KAFKA_TOPIC_PAYMENT, orderRequest);

    }
}
