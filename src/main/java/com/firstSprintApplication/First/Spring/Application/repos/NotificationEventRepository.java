package com.firstSprintApplication.First.Spring.Application.repos;

import com.firstSprintApplication.First.Spring.Application.models.NotificationEvent;
import com.firstSprintApplication.First.Spring.Application.models.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface NotificationEventRepository extends JpaRepository<NotificationEvent,Long> {

    Optional<NotificationEvent> findByIdempotencyKey(String idempotencyKey);

    boolean existsByIdempotencyKey(String idempotencyKey);
}
