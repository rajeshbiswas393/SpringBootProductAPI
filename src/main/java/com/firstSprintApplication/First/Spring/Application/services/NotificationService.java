package com.firstSprintApplication.First.Spring.Application.services;

import com.firstSprintApplication.First.Spring.Application.dtos.OrderRequest;
import com.firstSprintApplication.First.Spring.Application.utils.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    @Autowired
    private KafkaTemplate<String, OrderRequest> kafkaTemplate;

    @KafkaListener(topics = Constants.KAFKA_TOPIC_NOTIFICATION, groupId = "local-test-group")
    public void processing(OrderRequest orderRequest) throws InterruptedException {

        System.out.println("Processing Notification service for order: " + orderRequest.getOrderId()+" Topic: "+Constants.KAFKA_TOPIC_NOTIFICATION);

        Thread.sleep(5000);

        System.out.println("Order Processing pipeline ended!!");

    }
}
