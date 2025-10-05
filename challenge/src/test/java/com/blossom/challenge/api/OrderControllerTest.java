package com.blossom.challenge.api;

import com.blossom.challenge.application.service.OrderService;
import com.blossom.challenge.domain.model.Order;
import com.blossom.challenge.infrastructure.security.JwtProvider;
import com.blossom.challenge.api.dto.OrderDto;
import com.blossom.challenge.api.dto.ProductDto;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private OrderService orderService;

    @MockBean
    private JwtProvider jwtProvider;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("POST /api/orders crea una orden con token y devuelve OrderDto")
    void createOrder_success() throws Exception {
        Long userId = 1L;
        String token = "fake.jwt.token";
        Order order = new Order(10L, userId, LocalDateTime.now(), List.of(1L,2L));
        OrderDto orderDto = new OrderDto();
        orderDto.setId(order.getId());
        orderDto.setUserId(order.getUserId());
        orderDto.setCreatedAt(order.getCreatedAt());
        ProductDto p1 = new ProductDto(); p1.setId(1L); p1.setName("Laptop"); p1.setPrice(1200.0);
        ProductDto p2 = new ProductDto(); p2.setId(2L); p2.setName("Mouse"); p2.setPrice(25.0);
        orderDto.setProducts(List.of(p1,p2));

        Mockito.when(jwtProvider.extractUserId(token)).thenReturn(userId);
        Mockito.when(orderService.createOrder(eq(userId), anyList())).thenReturn(order);
        Mockito.when(orderService.toDto(order)).thenReturn(orderDto);

        Map<String, List<Long>> body = Map.of("productIds", List.of(1L,2L));

        mockMvc.perform(post("/api/orders")
                .header("Authorization", "Bearer " + token)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(body)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(10)))
                .andExpect(jsonPath("$.products", hasSize(2)))
                .andExpect(jsonPath("$.products[0].name", is("Laptop")));

        Mockito.verify(orderService).createOrder(eq(userId), anyList());
    }

    @Test
    @DisplayName("GET /api/orders/my devuelve las órdenes DTO del usuario autenticado")
    void myOrders_success() throws Exception {
        Long userId = 1L;
        String token = "fake.jwt.token";

        OrderDto orderDto = new OrderDto();
        orderDto.setId(5L);
        orderDto.setUserId(userId);
        orderDto.setCreatedAt(LocalDateTime.now());
        ProductDto p = new ProductDto(); p.setId(1L); p.setName("Laptop"); p.setPrice(1000.0);
        orderDto.setProducts(List.of(p));

        Mockito.when(jwtProvider.extractUserId(token)).thenReturn(userId);
        Mockito.when(orderService.getOrdersDtoByUser(userId)).thenReturn(List.of(orderDto));

        mockMvc.perform(get("/api/orders/my")
                .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].products[0].name", is("Laptop")));

        Mockito.verify(orderService).getOrdersDtoByUser(userId);
    }

    @Test
    @DisplayName("GET /api/orders lista todas las órdenes (admin)")
    void listAll_success() throws Exception {
        List<Order> orders = List.of(
                new Order(5L, 1L, LocalDateTime.now(), List.of(1L)),
                new Order(6L, 2L, LocalDateTime.now(), List.of(2L))
        );
        Mockito.when(orderService.listAll()).thenReturn(orders);

        mockMvc.perform(get("/api/orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].id", is(5)));

        Mockito.verify(orderService).listAll();
    }
}
