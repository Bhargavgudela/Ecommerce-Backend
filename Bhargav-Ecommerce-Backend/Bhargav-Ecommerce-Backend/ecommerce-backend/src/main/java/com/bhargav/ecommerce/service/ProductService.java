package com.bhargav.ecommerce.service;

import com.bhargav.ecommerce.dto.ProductRequest;
import com.bhargav.ecommerce.entity.Product;
import com.bhargav.ecommerce.exception.ProductNotFoundException;
import com.bhargav.ecommerce.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product create(ProductRequest request) {
        Product product = new Product(request.title(), request.price(), request.description(),
                request.category(), request.image());
        return productRepository.save(product);
    }

    public Page<Product> getAll(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    public Page<Product> search(String keyword, Pageable pageable) {
        return productRepository.findByTitleContainingIgnoreCaseOrCategoryContainingIgnoreCase(
                keyword, keyword, pageable);
    }

    public Product getById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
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

    public void delete(Long id) {
        Product product = getById(id);
        productRepository.delete(product);
    }
}
