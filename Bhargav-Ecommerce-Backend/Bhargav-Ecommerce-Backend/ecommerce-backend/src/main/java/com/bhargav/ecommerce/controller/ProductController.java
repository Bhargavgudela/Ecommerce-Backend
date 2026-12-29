package com.bhargav.ecommerce.controller;

import com.bhargav.ecommerce.dto.ProductRequest;
import com.bhargav.ecommerce.entity.Product;
import com.bhargav.ecommerce.service.ProductService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Create a new product
    @PostMapping
    public ResponseEntity<Product> createProduct(
            @Valid @RequestBody ProductRequest request) {

        Product product = productService.create(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(product);
    }

    // Retrieve products with pagination and sorting
    @GetMapping
    public ResponseEntity<Page<Product>> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        validatePagination(page, size);

        Sort sort = "desc".equalsIgnoreCase(direction)
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Page<Product> products = productService.getAll(
                PageRequest.of(page, size, sort));

        return ResponseEntity.ok(products);
    }

    // Search products by title or category
    @GetMapping("/search")
    public ResponseEntity<Page<Product>> searchProducts(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        if (keyword == null || keyword.isBlank()) {
            throw new IllegalArgumentException(
                    "Search keyword cannot be empty.");
        }

        validatePagination(page, size);

        Page<Product> results = productService.search(
                keyword.trim(),
                PageRequest.of(
                        page,
                        size,
                        Sort.by("title").ascending()));

        return ResponseEntity.ok(results);
    }

    // Retrieve a product by ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(
            @PathVariable Long id) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                    "Product ID must be greater than zero.");
        }

        return ResponseEntity.ok(productService.getById(id));
    }

    // Update an existing product
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequest request) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                    "Product ID must be greater than zero.");
        }

        Product updatedProduct = productService.update(id, request);

        return ResponseEntity.ok(updatedProduct);
    }

    // Delete a product
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(
            @PathVariable Long id) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                    "Product ID must be greater than zero.");
        }

        productService.delete(id);

        return ResponseEntity.noContent().build();
    }

    // Common pagination validation
    private void validatePagination(int page, int size) {

        if (page < 0) {
            throw new IllegalArgumentException(
                    "Page number cannot be negative.");
        }

        if (size < 1 || size > 100) {
            throw new IllegalArgumentException(
                    "Page size must be between 1 and 100.");
        }
    }
}
