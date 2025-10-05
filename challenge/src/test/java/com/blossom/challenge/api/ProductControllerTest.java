package com.blossom.challenge.api;

import com.blossom.challenge.application.service.ProductService;
import com.blossom.challenge.domain.model.Product;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.hamcrest.Matchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("POST /api/products debe crear y devolver un producto")
    void createProduct() throws Exception {
        Product product = new Product(1L, "Laptop", "Tech", new BigDecimal(1200.0), "desc");
        Mockito.when(service.create((Product) any(Product.class))).thenReturn(product);

        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(product)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.name", is("Laptop")))
                .andExpect(jsonPath("$.category", is("Tech")))
                .andExpect(jsonPath("$.price", is(1200.0)));

        Mockito.verify(service).create((Product) any(Product.class));
    }

    @Test
    @DisplayName("GET /api/products debe listar productos")
    void listProducts() throws Exception {
        List<Product> products = List.of(
                new Product(1L, "Laptop", "Tech", new BigDecimal(1200.0), "desc"),
                new Product(2L, "Mouse", "Acc", new BigDecimal(25.0), "desc")
        );
        Mockito.when(service.list()).thenReturn(products);

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].name", is("Laptop")))
                .andExpect(jsonPath("$[1].name", is("Mouse")));

        Mockito.verify(service).list();
    }

    @Test
    @DisplayName("GET /api/products/search debe filtrar productos por parámetros")
    void searchProducts() throws Exception {
        List<Product> products = List.of(new Product(1L, "Laptop", "Tech", new BigDecimal(1200.0), "desc"));
        Mockito.when(service.search("Laptop", "Tech", 1000.0, 1500.0)).thenReturn(products);

        mockMvc.perform(get("/api/products/search")
                .param("name", "Laptop")
                .param("category", "Tech")
                .param("minPrice", "1000")
                .param("maxPrice", "1500"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].name", is("Laptop")));

        Mockito.verify(service).search("Laptop", "Tech", 1000.0, 1500.0);
    }

    @Test
    @DisplayName("DELETE /api/products/{id} debe eliminar el producto")
    void deleteProduct() throws Exception {
        mockMvc.perform(delete("/api/products/{id}", 1L))
                .andExpect(status().isNoContent());

        Mockito.verify(service).delete(1L);
    }
}
