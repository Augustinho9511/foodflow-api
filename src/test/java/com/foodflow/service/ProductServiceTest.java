package com.foodflow.service;

import com.foodflow.dto.product.ProductRequestDTO;
import com.foodflow.dto.product.ProductResponseDTO;
import com.foodflow.exception.BusinessException;
import com.foodflow.model.entity.Product;
import com.foodflow.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void shouldFindProductByIdSuccessfully() {
        Long productId = 1L;
        Product mockProduct = new Product();
        mockProduct.setId(productId);
        mockProduct.setName("Hambúrguer");
        mockProduct.setPrice(BigDecimal.valueOf(25.0));

        when(productRepository.findById(productId)).thenReturn(Optional.of(mockProduct));

        ProductResponseDTO result = productService.findProductById(productId);

        assertNotNull(result);
        assertEquals("Hambúrguer", result.getName());
        verify(productRepository, times(1)).findById(productId);
    }

    @Test
    void shouldThrowExceptionWhenProductNotFound() {
        Long productId = 99L;
        when(productRepository.findById(productId)).thenReturn(Optional.empty());

        BusinessException exception = assertThrows(BusinessException.class, () -> {
            productService.findProductById(productId);
        });

        assertEquals("Product not found with id: " + productId, exception.getMessage());
        verify(productRepository, times(1)).findById(productId);
    }

    @Test
    void shouldCreateProductSuccessfully() {
        ProductRequestDTO requestDTO = new ProductRequestDTO();
        requestDTO.setName("Pizza");
        requestDTO.setPrice(BigDecimal.valueOf(45.0));

        when(productRepository.save(any(Product.class))).thenAnswer(invocation -> {
            Product savedProduct = invocation.getArgument(0);
            savedProduct.setId(1L);
            return savedProduct;
        });

        ProductResponseDTO result = productService.createProduct(requestDTO);

        assertNotNull(result);
        assertEquals("Pizza", result.getName());
        assertEquals(BigDecimal.valueOf(45.0), result.getPrice());
        verify(productRepository, times(1)).save(any(Product.class));
    }
}