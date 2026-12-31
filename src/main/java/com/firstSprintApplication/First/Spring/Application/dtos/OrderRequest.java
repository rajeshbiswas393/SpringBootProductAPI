package com.firstSprintApplication.First.Spring.Application.dtos;

import lombok.Data;

@Data
public class OrderRequest {
    private Long orderId;
    private Long userId;
    private Double amount;
    private String idempotencyKey;
    private String reasonOfFailure;
    private String status;
}
