package com.firstSprintApplication.First.Spring.Application.repos;

import com.firstSprintApplication.First.Spring.Application.models.InventoryEvent;
import com.firstSprintApplication.First.Spring.Application.models.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface InventoryEventRepository extends JpaRepository<InventoryEvent, Long> {

    Optional<InventoryEvent> findByIdempotencyKey(String idempotencyKey);

    boolean existsByIdempotencyKey(String idempotencyKey);
}
