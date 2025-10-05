package com.blossom.challenge.application.service;

import com.blossom.challenge.domain.model.Order;
import com.blossom.challenge.domain.repository.OrderRepository;
import com.blossom.challenge.domain.repository.ProductRepository;
import com.blossom.challenge.api.dto.*;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepository repo;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository repo, ProductRepository productRepository) {
        this.repo = repo;
        this.productRepository = productRepository;
    }

    public Order createOrder(Long userId, List<Long> productIds) {
        Order o = new Order(null, userId, LocalDateTime.now(), productIds);
        return repo.save(o);
    }

    public List<Order> getOrdersByUser(Long userId) {
        return repo.findByUserId(userId);
    }

    public List<Order> listAll() {
        return repo.findAll();
    }

    public List<OrderDto> getOrdersDtoByUser(Long userId) {
        List<Order> orders = getOrdersByUser(userId); // si ya tienes getOrdersByUser
        return orders.stream().map(this::toDto).toList();
    }

    public OrderDto toDto(Order order) {
        OrderDto dto = new OrderDto();
        dto.setId(order.getId());
        dto.setUserId(order.getUserId());
        dto.setCreatedAt(order.getCreatedAt());
        List<ProductDto> products = order.getProductIds().stream()
            .map(productRepository::findById)
            .filter(Optional::isPresent)
            .map(opt -> {
                var p = opt.get();
                ProductDto pd = new ProductDto();
                pd.setId(p.getId());
                pd.setName(p.getName());
                pd.setCategory(p.getCategory());
                pd.setPrice(p.getPrice().doubleValue());
                pd.setDescription(p.getDescription());
                return pd;
            }).toList();
        dto.setProducts(products);
        return dto;
    }

}
