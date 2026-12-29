package com.bhargav.ecommerce.service;

import com.bhargav.ecommerce.dto.ProductRequest;
import com.bhargav.ecommerce.entity.Product;
import com.bhargav.ecommerce.exception.ProductNotFoundException;
import com.bhargav.ecommerce.repository.ProductRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@Transactional(readOnly = true)
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional
    public Product create(ProductRequest request) {
        Product product = new Product(
                request.title(),
                request.price(),
                request.description(),
                request.category(),
                request.image()
        );

        return productRepository.save(product);
    }

    public Page<Product> getAll(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    public Page<Product> search(String keyword, Pageable pageable) {
        return productRepository
                .findByTitleContainingIgnoreCaseOrCategoryContainingIgnoreCase(
                        keyword.trim(),
                        keyword.trim(),
                        pageable
                );
    }

    public Page<Product> searchByTitle(String title, Pageable pageable) {
        return productRepository.findByTitleContainingIgnoreCase(
                title.trim(), pageable
        );
    }

    public Page<Product> searchByCategory(String category, Pageable pageable) {
        return productRepository.findByCategoryContainingIgnoreCase(
                category.trim(), pageable
        );
    }

    public Page<Product> findByPriceRange(
            BigDecimal minPrice,
            BigDecimal maxPrice,
            Pageable pageable) {

        if (minPrice == null || maxPrice == null
                || minPrice.compareTo(BigDecimal.ZERO) <= 0
                || maxPrice.compareTo(minPrice) < 0) {
            throw new IllegalArgumentException("Invalid price range.");
        }

        return productRepository.findByPriceBetween(
                minPrice, maxPrice, pageable
        );
    }

    public Page<Product> findByMaximumPrice(
            BigDecimal price,
            Pageable pageable) {

        if (price == null || price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Price must be greater than zero."
            );
        }

        return productRepository.findByPriceLessThanEqual(price, pageable);
    }

    public Product getById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                    "Product ID must be greater than zero."
            );
        }

        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    @Transactional
    public Product update(Long id, ProductRequest request) {
        Product product = getById(id);

        product.setTitle(request.title());
        product.setPrice(request.price());
        product.setDescription(request.description());
        product.setCategory(request.category());
        product.setImage(request.image());

        return productRepository.save(product);
    }

    @Transactional
    public void delete(Long id) {
        Product product = getById(id);
        productRepository.delete(product);
    }
}
