package com.blossom.challenge.infrastructure.persistence;

import com.blossom.challenge.domain.model.Product;
import com.blossom.challenge.domain.repository.ProductRepository;
import com.blossom.challenge.infrastructure.persistence.entity.ProductEntity;
import com.blossom.challenge.infrastructure.persistence.jpa.ProductRepositoryJpa;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Component
public class ProductRepositoryAdapter implements ProductRepository {

    private final ProductRepositoryJpa jpa;

    public ProductRepositoryAdapter(ProductRepositoryJpa jpa) {
        this.jpa = jpa;
    }

    @Override
    public Product save(Product product) {
        ProductEntity entity = toEntity(product);
        return toDomain(jpa.save(entity));
    }

    @Override
    public Optional<Product> findById(Long id) {
        return jpa.findById(id).map(this::toDomain);
    }

    @Override
    public List<Product> findAll() {
        return jpa.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public void deleteById(Long id) {
        jpa.deleteById(id);
    }

    @Override
    public List<Product> search(String name, String category, Double minPrice, Double maxPrice) {
        return jpa.findByNameContainingIgnoreCaseAndCategoryContainingIgnoreCaseAndPriceBetween(
                        name == null ? "" : name,
                        category == null ? "" : category,
                        BigDecimal.valueOf(minPrice == null ? 0 : minPrice),
                        BigDecimal.valueOf(maxPrice == null ? Double.MAX_VALUE : maxPrice)
                )
                .stream()
                .map(this::toDomain)
                .toList();
    }

    private ProductEntity toEntity(Product p) {
        ProductEntity e = new ProductEntity();
        e.setId(p.getId());
        e.setName(p.getName());
        e.setCategory(p.getCategory());
        e.setPrice(p.getPrice());
        e.setDescription(p.getDescription());
        return e;
    }

    private Product toDomain(ProductEntity e) {
        return new Product(e.getId(), e.getName(), e.getCategory(), e.getPrice(), e.getDescription());
    }
}
