package com.blossom.challenge.domain.repository;

import com.blossom.challenge.domain.model.Product;
import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    Product save(Product product);
    Optional<Product> findById(Long id);
    List<Product> findAll();
    void deleteById(Long id);
    List<Product> search(String name, String category, Double minPrice, Double maxPrice);
}
