package com.example.order_management.inventory.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record InventoryDto(
     Long id,
     @NotNull(message="Product ID is required.")
     @Min(value =1, message = "Product Id must be positive.")
     Long productId,

     @NotNull(message="Quantity is required.")
     @Min(value =0, message = "Quantity must be positive.")
     Integer quantity,

     @NotNull(message="Reserved quantity is required.")
     @Min(value =0, message = "Reserved quantity must be positive.")
     Integer reservedQuantity,
     Integer availableQuantity,
     LocalDateTime lastUpdated
) {
}
