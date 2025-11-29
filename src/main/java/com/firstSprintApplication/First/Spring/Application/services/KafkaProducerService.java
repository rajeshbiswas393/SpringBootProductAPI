package com.firstSprintApplication.First.Spring.Application.services;

import com.firstSprintApplication.First.Spring.Application.utils.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public void sendEmailMessage(String message) {
        kafkaTemplate.send(Constants.KAFKA_TOPIC_EMAIL, message);
        System.out.println("Message Sent: " + message);
        return;
    }
    public void sendSMSMessage(String message) {
        kafkaTemplate.send(Constants.KAFKA_TOPIC_SMS, message);
        System.out.println("Message Sent: " + message);
        return;
    }
}
