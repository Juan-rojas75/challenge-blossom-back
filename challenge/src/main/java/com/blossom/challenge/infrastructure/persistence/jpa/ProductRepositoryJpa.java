package com.blossom.challenge.infrastructure.persistence.jpa;

import com.blossom.challenge.infrastructure.persistence.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepositoryJpa extends JpaRepository<ProductEntity, Long> {

    List<ProductEntity> findByNameContainingIgnoreCaseAndCategoryContainingIgnoreCaseAndPriceBetween(
            String name, String category, BigDecimal minPrice, BigDecimal maxPrice);
}