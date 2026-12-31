package com.firstSprintApplication.First.Spring.Application.repos;

import com.firstSprintApplication.First.Spring.Application.models.BaseEntrity;
import com.firstSprintApplication.First.Spring.Application.models.Order;
import com.firstSprintApplication.First.Spring.Application.models.PaymentEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentEventRepository extends JpaRepository<PaymentEvent,Long> {

    Optional<PaymentEvent> findByIdempotencyKey(String idempotencyKey);

    boolean existsByIdempotencyKey(String idempotencyKey);
}
