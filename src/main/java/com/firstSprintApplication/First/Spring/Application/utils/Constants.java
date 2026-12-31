package com.firstSprintApplication.First.Spring.Application.utils;

import org.hibernate.annotations.Comment;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class Constants {
    public static final String KAFKA_TOPIC_EMAIL = "kafka-topic-send-email";
    public static final String KAFKA_TOPIC_SMS = "kafka-topic-send-sms";
    public static final String KAFKA_TOPIC_INVENTORY = "kafka-topic-inventory-service";
    public static final String KAFKA_TOPIC_PAYMENT = "kafka-topic-payment-service";
    public static final String KAFKA_TOPIC_NOTIFICATION = "kafka-topic-notification-service";
    public static final String KAFKA_TOPIC_INVENTOTY_FAILED = "kafka-topic-notification-service-failed";
    public static final String KAFKA_TOPIC_PAYMENT_FAILED = "kafka-topic-payment-service-failed";
    public static final String KAFKA_TOPIC_ORDER_SUCCESSFUL = "kafka-topic-order-service-success";
    public static enum OrderStatus {
        PENDING,
        CONFIRMED,
        PROCESSING,
        SHIPPED,
        PAYMENT_FAILED,
        DELIVERED,
        CANCELLED,
        SUCCESS
    }

    public static enum ERROR_CODE {
        USER_NOT_FOUND,
        ORDER_NOT_FOUND,
        INVALID_ORDER,
        DUPLICATE_ORDER,
        IDEMPOTENCY_ORDER,
        PAYMENT_FAILED,
        CANCELLED
    }

    public static final Map<String, String> ERRORS = Map.of(
            "USER_NOT_FOUND", "User does not exist",
            "ORDER_NOT_FOUND", "Order does not exist",
            "INVALID_ORDER", "Invalid order details",
            "DUPLICATE_ORDER", "Order already exists",
            "IDEMPOTENCY_ORDER", "Idempotency key already exist",
            "CANCELLED", "Order have been cancelled",
            "PAYMENT_FAILED","Payment failed"
    );
}
