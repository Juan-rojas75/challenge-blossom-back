package com.blossom.challenge.application.service;

import com.blossom.challenge.api.dto.OrderDto;
import com.blossom.challenge.domain.model.Order;
import com.blossom.challenge.domain.model.Product;
import com.blossom.challenge.domain.repository.OrderRepository;
import com.blossom.challenge.domain.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private OrderService orderService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    @DisplayName("Debería crear una orden correctamente")
    void createOrder_success() {
        Long userId = 1L;
        List<Long> productIds = List.of(1L, 2L);
        Order mockOrder = new Order(10L, userId, LocalDateTime.now(), productIds);

        when(orderRepository.save(any(Order.class))).thenReturn(mockOrder);

        Order result = orderService.createOrder(userId, productIds);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(10L);
        assertThat(result.getProductIds()).containsExactly(1L, 2L);
        verify(orderRepository).save(any(Order.class));
    }

    @Test
    @DisplayName("Debería retornar las órdenes de un usuario")
    void getOrdersByUser_success() {
        Long userId = 1L;
        List<Order> orders = List.of(new Order(5L, userId, LocalDateTime.now(), List.of(1L)));
        when(orderRepository.findByUserId(userId)).thenReturn(orders);

        List<Order> result = orderService.getOrdersByUser(userId);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getId()).isEqualTo(5L);
        verify(orderRepository).findByUserId(userId);
    }

    @Test
    @DisplayName("Debería listar todas las órdenes")
    void listAll_success() {
        List<Order> orders = List.of(
                new Order(5L, 1L, LocalDateTime.now(), List.of(1L)),
                new Order(6L, 2L, LocalDateTime.now(), List.of(2L))
        );
        when(orderRepository.findAll()).thenReturn(orders);

        List<Order> result = orderService.listAll();

        assertThat(result).hasSize(2);
        verify(orderRepository).findAll();
    }

    @Test
    @DisplayName("Debería mapear una orden a OrderDto con productos")
    void toDto_success() {
        Order order = new Order(5L, 1L, LocalDateTime.now(), List.of(1L, 2L));

        when(productRepository.findById(1L)).thenReturn(Optional.of(
                new Product(1L, "Laptop", "Tech", new BigDecimal(1200.0), "desc")));
        when(productRepository.findById(2L)).thenReturn(Optional.of(
                new Product(2L, "Mouse", "Acc", new BigDecimal(25.0), "desc")));

        OrderDto dto = orderService.toDto(order);

        assertThat(dto.getId()).isEqualTo(5L);
        assertThat(dto.getProducts()).hasSize(2);
        assertThat(dto.getProducts().get(0).getName()).isEqualTo("Laptop");
        verify(productRepository, times(2)).findById(anyLong());
    }

    @Test
    @DisplayName("Debería obtener las órdenes de usuario como DTO")
    void getOrdersDtoByUser_success() {
        Long userId = 1L;
        List<Order> orders = List.of(new Order(5L, userId, LocalDateTime.now(), List.of(1L)));
        when(orderRepository.findByUserId(userId)).thenReturn(orders);
        when(productRepository.findById(1L)).thenReturn(Optional.of(
                new Product(1L, "Laptop", "Tech", new BigDecimal(1200.0), "desc")));

        List<OrderDto> dtos = orderService.getOrdersDtoByUser(userId);

        assertThat(dtos).hasSize(1);
        assertThat(dtos.get(0).getProducts().get(0).getName()).isEqualTo("Laptop");
        verify(orderRepository).findByUserId(userId);
        verify(productRepository).findById(1L);
    }
}
