package com.example.order_management.product.dtos;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductDto(
        Long id,

        @NotBlank(message = "Name cannot be empty.")
        @Size(max = 150, message = "Name cannot be more than 150 characters.")
        String name,

        String description,

        @Size(max = 50, message = "SKU cannot be more than 50 characters.")
        @NotBlank(message = "SKU cannot be empty.")
        String sku,

        @NotNull(message = "Price cannot be empty")
        BigDecimal price,

        ProductCategoryDto productCategory,

        LocalDateTime createdAt,
        LocalDateTime updatedAt,

        int availableQuantity
) {
}
