package com.firstSprintApplication.First.Spring.Application.services;

import com.firstSprintApplication.First.Spring.Application.dtos.OrderRequest;
import com.firstSprintApplication.First.Spring.Application.utils.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    @Autowired
    private KafkaTemplate<String, OrderRequest> kafkaTemplate;

    @KafkaListener(topics = Constants.KAFKA_TOPIC_PAYMENT, groupId = "local-test-group")
    public void processing(OrderRequest orderRequest) throws InterruptedException {

        System.out.println("Processing Payment service for order: " + orderRequest.getOrderId()+" Topic: "+Constants.KAFKA_TOPIC_PAYMENT);

        Thread.sleep(5000);

        kafkaTemplate.send(Constants.KAFKA_TOPIC_NOTIFICATION, orderRequest);

    }
}
