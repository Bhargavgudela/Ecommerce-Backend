package com.bhargav.ecommerce.repository;

import com.bhargav.ecommerce.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Page<Product> findByTitleContainingIgnoreCaseOrCategoryContainingIgnoreCase(
            String titleKeyword,
            String categoryKeyword,
            Pageable pageable
    );

    Page<Product> findByTitleContainingIgnoreCase(
            String title,
            Pageable pageable
    );

    Page<Product> findByCategoryContainingIgnoreCase(
            String category,
            Pageable pageable
    );

    Page<Product> findByPriceBetween(
            BigDecimal minPrice,
            BigDecimal maxPrice,
            Pageable pageable
    );

    Page<Product> findByPriceLessThanEqual(
            BigDecimal price,
            Pageable pageable
    );
}
