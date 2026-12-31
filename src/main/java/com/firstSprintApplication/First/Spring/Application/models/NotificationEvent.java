package com.firstSprintApplication.First.Spring.Application.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "notification_events")
public class NotificationEvent extends BaseEntrity {
    @Column(unique = true, nullable = false)
    private String idempotencyKey;
    @Column(unique = true, nullable = false)
    private Long orderID;
    private String status;
    private String reasonOfFailure;
}
