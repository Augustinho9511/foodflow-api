package com.foodflow.controller;

import com.foodflow.dto.product.ProductResponseDTO;
import com.foodflow.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService productService;

    @Test
    @WithMockUser
    void shouldReturnProductByIdSuccessfully() throws Exception {
        Long productId = 1L;
        ProductResponseDTO mockResponse = new ProductResponseDTO();
        mockResponse.setId(productId);
        mockResponse.setName("X-Burger Especial");
        mockResponse.setPrice(BigDecimal.valueOf(29.90));

        when(productService.findProductById(eq(productId))).thenReturn(mockResponse);

        mockMvc.perform(get("/api/products/{id}", productId)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(productId))
                .andExpect(jsonPath("$.name").value("X-Burger Especial"))
                .andExpect(jsonPath("$.price").value(29.90));
    }
}