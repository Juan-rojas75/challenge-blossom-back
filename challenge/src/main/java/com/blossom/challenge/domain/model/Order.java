package com.blossom.challenge.domain.model;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;

@Data
public class Order {
    private Long id;
    private Long userId;
    private LocalDateTime createdAt;
    private List<Long> productIds;

    public Order(Long id, Long userId, LocalDateTime createdAt, List<Long> productIds) {
        this.id = id;
        this.userId = userId;
        this.createdAt = createdAt;
        this.productIds = productIds;
    }

}
