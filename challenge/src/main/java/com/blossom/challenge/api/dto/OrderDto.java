package com.blossom.challenge.api.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;

@Data
public class OrderDto {
    private Long id;
    private Long userId;
    private LocalDateTime createdAt;
    private List<ProductDto> products;
}
