package com.firstSprintApplication.First.Spring.Application.services;

import com.firstSprintApplication.First.Spring.Application.dtos.OrderRequest;
import com.firstSprintApplication.First.Spring.Application.utils.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {
    @Autowired
    private KafkaTemplate<String, OrderRequest> kafkaTemplate;

    public void sendEmailMessage(OrderRequest orderRequest) {
        kafkaTemplate.send(Constants.KAFKA_TOPIC_EMAIL, orderRequest);
        System.out.println("Message Sent order Id: " + orderRequest.getOrderId());
        return;
    }
    public void sendSMSMessage(OrderRequest orderRequest) {
        kafkaTemplate.send(Constants.KAFKA_TOPIC_SMS, orderRequest);
        System.out.println("Message Order Id: " + orderRequest.getOrderId());
        return;
    }
}
