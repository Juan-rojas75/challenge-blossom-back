package com.blossom.challenge.api;

import com.blossom.challenge.application.service.OrderService;
import com.blossom.challenge.domain.model.Order;
import com.blossom.challenge.infrastructure.security.JwtProvider;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.blossom.challenge.api.dto.OrderDto;

import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;
    private final JwtProvider jwtProvider;

    public OrderController(OrderService service, JwtProvider jwtProvider) {
        this.service = service;
        this.jwtProvider = jwtProvider;
    }

    // Crear pedido para el usuario autenticado
    // @PostMapping
    // public ResponseEntity<Order> createOrder(@RequestBody Map<String, List<Long>> body,
    //                                         HttpServletRequest request) {
    //     String authHeader = request.getHeader("Authorization");
    //     if (authHeader == null || !authHeader.startsWith("Bearer ")) {
    //         throw new RuntimeException("Token no encontrado");
    //     }
    //     String token = authHeader.substring(7);
    //     Long userId = jwtProvider.extractUserId(token);

    //     Order order = service.createOrder(userId, body.get("productIds"));
    //     return ResponseEntity.ok(order);
    // }

    // // Historial de órdenes del usuario autenticado
    // @GetMapping("/my")
    // public ResponseEntity<List<Order>> myOrders(HttpServletRequest request) {
    //     String authHeader = request.getHeader("Authorization");
    //     if (authHeader == null || !authHeader.startsWith("Bearer ")) {
    //         throw new RuntimeException("Token no encontrado");
    //     }
    //     String token = authHeader.substring(7);
    //     Long userId = jwtProvider.extractUserId(token);
    //     return ResponseEntity.ok(service.getOrdersByUser(userId));
    // }

    @PostMapping
    public ResponseEntity<OrderDto> createOrder(@RequestBody Map<String, List<Long>> body,
                                                HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = jwtProvider.extractUserId(token);
        Order order = service.createOrder(userId, body.get("productIds"));
        return ResponseEntity.ok(service.toDto(order));
    }

    @GetMapping("/my")
    public ResponseEntity<List<OrderDto>> myOrders(HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = jwtProvider.extractUserId(token);
        return ResponseEntity.ok(service.getOrdersDtoByUser(userId));
    }


    // (Opcional) Admin: ver todas las órdenes
    @GetMapping
    public ResponseEntity<List<Order>> listAll() {
        return ResponseEntity.ok(service.listAll());
    }
}
