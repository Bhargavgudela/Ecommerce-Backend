package com.bhargav.ecommerce.repository;

import com.bhargav.ecommerce.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Page<Product> findByTitleContainingIgnoreCaseOrCategoryContainingIgnoreCase(
            String titleKeyword, String categoryKeyword, Pageable pageable);

}
