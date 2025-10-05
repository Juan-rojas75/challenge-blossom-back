package com.blossom.challenge.infrastructure.persistence;

import com.blossom.challenge.domain.model.Order;
import com.blossom.challenge.domain.repository.OrderRepository;
import com.blossom.challenge.infrastructure.persistence.entity.OrderEntity;
import com.blossom.challenge.infrastructure.persistence.jpa.OrderRepositoryJpa;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class OrderRepositoryAdapter implements OrderRepository {

    private final OrderRepositoryJpa jpa;

    public OrderRepositoryAdapter(OrderRepositoryJpa jpa) {
        this.jpa = jpa;
    }

    @Override
    public Order save(Order order) {
        return toDomain(jpa.save(toEntity(order)));
    }

    @Override
    public Optional<Order> findById(Long id) {
        return jpa.findById(id).map(this::toDomain);
    }

    @Override
    public List<Order> findByUserId(Long userId) {
        return jpa.findByUserId(userId).stream().map(this::toDomain).toList();
    }

    @Override
    public List<Order> findAll() {
        return jpa.findAll().stream().map(this::toDomain).toList();
    }

    private OrderEntity toEntity(Order o) {
        OrderEntity e = new OrderEntity();
        e.setId(o.getId());
        e.setUserId(o.getUserId());
        e.setCreatedAt(o.getCreatedAt());
        e.setProductIds(o.getProductIds());
        return e;
    }

    private Order toDomain(OrderEntity e) {
        return new Order(e.getId(), e.getUserId(), e.getCreatedAt(), e.getProductIds());
    }
}
