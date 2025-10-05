package com.blossom.challenge.application.service;

import com.blossom.challenge.domain.model.Product;
import com.blossom.challenge.domain.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.math.BigDecimal;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    @DisplayName("Debería crear un producto correctamente")
    void createProduct_success() {
        Product product = new Product(1L, "Laptop", "Tech", new BigDecimal(1200.0), "desc");
        when(repository.save(product)).thenReturn(product);

        Product result = service.create(product);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Laptop");
        verify(repository, times(1)).save(product);
    }

    @Test
    @DisplayName("Debería listar todos los productos")
    void listProducts_success() {
        List<Product> mockProducts = Arrays.asList(
                new Product(1L, "Laptop", "Tech", new BigDecimal(1200.0), "desc"),
                new Product(2L, "Mouse", "Acc", new BigDecimal(25.0), "desc")
        );
        when(repository.findAll()).thenReturn(mockProducts);

        List<Product> result = service.list();

        assertThat(result).hasSize(2);
        assertThat(result.get(0).getName()).isEqualTo("Laptop");
        verify(repository, times(1)).findAll();
    }

    @Test
    @DisplayName("Debería buscar productos con filtros")
    void searchProducts_success() {
        List<Product> mockProducts = List.of(
                new Product(1L, "Laptop", "Tech", new BigDecimal(1200.0), "desc")
        );
        when(repository.search("Laptop", "Tech", 1000.0, 1500.0)).thenReturn(mockProducts);

        List<Product> result = service.search("Laptop", "Tech", 1000.0, 1500.0);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getCategory()).isEqualTo("Tech");
        verify(repository).search("Laptop", "Tech", 1000.0, 1500.0);
    }

    @Test
    @DisplayName("Debería eliminar un producto por id")
    void deleteProduct_success() {
        Long productId = 1L;

        service.delete(productId);

        verify(repository, times(1)).deleteById(productId);
    }
}
