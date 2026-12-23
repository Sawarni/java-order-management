package com.example.order_management.product.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record ProductCategoryDto(
        Long id,

        @NotNull(message = "Category name cannot be empty")
        @Size(max = 100, message = "Category name must be less than 100 characters.")
        String name,
        String description,

        LocalDateTime createdAt
) {
}
