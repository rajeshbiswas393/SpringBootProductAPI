package com.firstSprintApplication.First.Spring.Application.services;

import com.firstSprintApplication.First.Spring.Application.dtos.OrderRequest;
import com.firstSprintApplication.First.Spring.Application.models.InventoryEvent;
import com.firstSprintApplication.First.Spring.Application.models.Order;
import com.firstSprintApplication.First.Spring.Application.repos.InventoryEventRepository;
import com.firstSprintApplication.First.Spring.Application.utils.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class InventoryService {

    @Autowired
    private KafkaTemplate<String, OrderRequest> kafkaTemplate;

    @Autowired
    private InventoryEventRepository inventoryEventRepository;

    @KafkaListener(topics = Constants.KAFKA_TOPIC_INVENTORY, groupId = "local-test-group")
    public void processing(OrderRequest orderRequest) throws InterruptedException {


        String idempotencyKey = orderRequest.getIdempotencyKey();
        Optional<InventoryEvent> existingInventoryEvent =
                inventoryEventRepository.findByIdempotencyKey(idempotencyKey);

        if (existingInventoryEvent.isPresent()) {
            // Return previously created order
            existingInventoryEvent.get().setReasonOfFailure(Constants.ERRORS.get(Constants.ERROR_CODE.IDEMPOTENCY_ORDER));
            kafkaTemplate.send(Constants.KAFKA_TOPIC_INVENTOTY_FAILED,orderRequest);
        }

        System.out.println("Processing Inventory service for order: " + orderRequest.getOrderId()+" Topic: "+Constants.KAFKA_TOPIC_INVENTORY);

        InventoryEvent inventoryEvent = new InventoryEvent();
        inventoryEvent.setOrderID(orderRequest.getOrderId());
        inventoryEvent.setIdempotencyKey(orderRequest.getIdempotencyKey());
        inventoryEvent.setStatus(Constants.OrderStatus.SUCCESS.name());

        InventoryEvent newInventoryEvent = inventoryEventRepository.save(inventoryEvent);

        kafkaTemplate.send(Constants.KAFKA_TOPIC_PAYMENT, orderRequest);

        return ;
    }

    @KafkaListener(topics = Constants.KAFKA_TOPIC_PAYMENT_FAILED, groupId = "local-test-group")
    public void processingFailure(OrderRequest orderRequest) throws InterruptedException {
        Optional<InventoryEvent> existingInventoryEvent = inventoryEventRepository.findByIdempotencyKey(orderRequest.getIdempotencyKey());

        InventoryEvent failedInventory = existingInventoryEvent.get();

        failedInventory.setStatus(orderRequest.getStatus());
        failedInventory.setReasonOfFailure(orderRequest.getReasonOfFailure());
        inventoryEventRepository.save(failedInventory);

        kafkaTemplate.send(Constants.KAFKA_TOPIC_INVENTOTY_FAILED,orderRequest);
        return;
    }
}
