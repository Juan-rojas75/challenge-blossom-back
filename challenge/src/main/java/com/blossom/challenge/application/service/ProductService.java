package com.blossom.challenge.application.service;

import com.blossom.challenge.domain.model.Product;
import com.blossom.challenge.domain.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product create(Product p) { return repository.save(p); }

    public List<Product> list() { return repository.findAll(); }

    public Optional<Product> findById(Long id) { return repository.findById(id); }

    public List<Product> search(String name, String category, Double minPrice, Double maxPrice) {
        return repository.search(name, category, minPrice, maxPrice);
    }

    public void delete(Long id) { repository.deleteById(id); }
}
