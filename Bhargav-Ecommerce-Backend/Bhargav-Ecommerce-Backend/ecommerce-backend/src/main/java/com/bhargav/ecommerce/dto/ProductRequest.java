package com.bhargav.ecommerce.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProductRequest(

        @NotBlank(message = "Product title is required")
        @Size(min = 3, max = 160,
                message = "Title must be between 3 and 160 characters")
        String title,

        @NotNull(message = "Product price is required")
        @DecimalMin(value = "0.01",
                message = "Price must be greater than zero")
        @Digits(integer = 8, fraction = 2,
                message = "Price can have at most 2 decimal places")
        BigDecimal price,

        @NotBlank(message = "Product description is required")
        @Size(max = 1000,
                message = "Description cannot exceed 1000 characters")
        String description,

        @NotBlank(message = "Product category is required")
        @Size(max = 100,
                message = "Category cannot exceed 100 characters")
        String category,

        @Pattern(
                regexp = "^(https?://).+|^$",
                message = "Image must be a valid HTTP or HTTPS URL"
        )
        @Size(max = 500,
                message = "Image URL cannot exceed 500 characters")
        String image

) {}
