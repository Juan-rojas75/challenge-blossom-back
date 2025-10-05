package com.blossom.challenge.domain.model;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class Product {
    private Long id;
    private String name;
    private String category;
    private BigDecimal price;
    private String description;

    public Product(Long id, String name, String category, BigDecimal price, String description) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.description = description;
    }
}
