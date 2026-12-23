package com.example.order_management.product.events;

public record NewProductCreatedEvent(
        Long productId,
        int quantity
) {
}
