package com.firstSprintApplication.First.Spring.Application.services;

import com.firstSprintApplication.First.Spring.Application.dtos.OrderRequest;
import com.firstSprintApplication.First.Spring.Application.models.PaymentEvent;
import com.firstSprintApplication.First.Spring.Application.repos.PaymentEventRepository;
import com.firstSprintApplication.First.Spring.Application.utils.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PaymentService {

    @Autowired
    private KafkaTemplate<String, OrderRequest> kafkaTemplate;

    @Autowired
    PaymentEventRepository paymentEventRepository;

    @KafkaListener(topics = Constants.KAFKA_TOPIC_PAYMENT, groupId = "local-test-group")
    public void processing(OrderRequest orderRequest) throws InterruptedException {

        Optional<PaymentEvent> existingPaymentEvent = paymentEventRepository.findByIdempotencyKey(orderRequest.getIdempotencyKey());

        if (existingPaymentEvent.isPresent()) {
            orderRequest.setReasonOfFailure(Constants.ERRORS.get(Constants.ERROR_CODE.IDEMPOTENCY_ORDER));
            orderRequest.setStatus(Constants.OrderStatus.PAYMENT_FAILED.name());
            kafkaTemplate.send(Constants.KAFKA_TOPIC_PAYMENT_FAILED,orderRequest);

        }

        System.out.println("Processing Payment service for order: " + orderRequest.getOrderId()+" Topic: "+Constants.KAFKA_TOPIC_PAYMENT);

        PaymentEvent paymentEvent = new PaymentEvent();

        paymentEvent.setOrderID(orderRequest.getOrderId());
        paymentEvent.setIdempotencyKey(orderRequest.getIdempotencyKey());
        paymentEvent.setStatus(Constants.OrderStatus.SUCCESS.name());

        paymentEventRepository.save(paymentEvent);


        kafkaTemplate.send(Constants.KAFKA_TOPIC_NOTIFICATION, orderRequest);

    }
}
