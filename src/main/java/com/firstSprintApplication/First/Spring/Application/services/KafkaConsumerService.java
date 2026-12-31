package com.firstSprintApplication.First.Spring.Application.services;

import com.firstSprintApplication.First.Spring.Application.dtos.OrderRequest;
import com.firstSprintApplication.First.Spring.Application.utils.Constants;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @KafkaListener(topics = Constants.KAFKA_TOPIC_EMAIL, groupId = "local-test-group")
    public void sendEmailListener(OrderRequest orderRequest) throws InterruptedException {

        Thread.sleep(5000);

        System.out.println("Message Received , Order Id: " + orderRequest.getOrderId()+" Topic: "+Constants.KAFKA_TOPIC_EMAIL);

    }

    @KafkaListener(topics = Constants.KAFKA_TOPIC_SMS, groupId = "local-test-group")
    public void sendSMSListener(OrderRequest orderRequest) throws InterruptedException {

        Thread.sleep(5000);

        System.out.println("Message Received, Order Id: " + orderRequest.getOrderId() + " Topic: "+Constants.KAFKA_TOPIC_SMS);
    }
}
