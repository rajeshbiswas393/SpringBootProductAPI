package com.firstSprintApplication.First.Spring.Application.services;

import com.firstSprintApplication.First.Spring.Application.utils.Constants;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @KafkaListener(topics = Constants.KAFKA_TOPIC_EMAIL, groupId = "local-test-group")
    public void sendEmailListener(String message) {
        System.out.println("Message Received: " + message);
    }

    @KafkaListener(topics = Constants.KAFKA_TOPIC_SMS, groupId = "local-test-group")
    public void sendSMSListener(String message) {
        System.out.println("Message Received: " + message);
    }
}
