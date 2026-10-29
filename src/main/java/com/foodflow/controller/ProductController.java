package com.foodflow.controller;


import com.foodflow.dto.product.ProductRequestDTO;
import com.foodflow.dto.product.ProductResponseDTO;
import com.foodflow.model.entity.Product;
import com.foodflow.repository.ProductRepository;
import com.foodflow.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> findProductById(@PathVariable Long id) {
        ProductResponseDTO product = productService.findProductById(id);
        return ResponseEntity.ok().body(product);
    }

    @GetMapping
    public ResponseEntity<List<ProductResponseDTO>> findAllProduct(){
        List<ProductResponseDTO> products = productService.findAll();
        return ResponseEntity.ok().body(products);
    }

    @GetMapping("/active")
    public ResponseEntity<List<ProductResponseDTO>> findActiveProducts() {
        List<ProductResponseDTO> products = productService.findActiveProducts();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/category")
    public ResponseEntity<List<ProductResponseDTO>> findProductByCategory(@RequestParam String category){
        List<ProductResponseDTO> products = productService.findProductsByCategory(category);
        return ResponseEntity.ok().body(products);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<ProductResponseDTO> createProduct(@Valid @RequestBody ProductRequestDTO requestDTO) {
        ProductResponseDTO newProduct = productService.createProduct(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(newProduct);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<ProductResponseDTO> updateProduct(@PathVariable Long id, @Valid @RequestBody ProductRequestDTO requestDTO) {
        ProductResponseDTO updateProduct = productService.updateProduct(id, requestDTO);
        return ResponseEntity.ok().body(updateProduct);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}
