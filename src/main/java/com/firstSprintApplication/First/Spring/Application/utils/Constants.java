package com.firstSprintApplication.First.Spring.Application.utils;

import org.hibernate.annotations.Comment;
import org.springframework.stereotype.Component;

@Component
public class Constants {
    public static final String KAFKA_TOPIC_EMAIL = "kafka-topic-send-email";
    public static final String KAFKA_TOPIC_SMS = "kafka-topic-send-sms";
    public static final String KAFKA_TOPIC_INVENTORY = "kafka-topic-inventory-service";
    public static final String KAFKA_TOPIC_PAYMENT = "kafka-topic-payment-service";
    public static final String KAFKA_TOPIC_NOTIFICATION = "kafka-topic-notification-service";
}
