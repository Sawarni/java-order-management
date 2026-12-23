package com.example.order_management.inventory.events;

import com.example.order_management.inventory.repositories.InventoryRepository;
import com.example.order_management.inventory.services.InventoryService;
import com.example.order_management.product.events.NewProductCreatedEvent;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@Slf4j
@RequiredArgsConstructor
public class NewProductCreatedEventListener {
    private final InventoryService inventoryService;

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onNewProductCreated(@NonNull NewProductCreatedEvent event) {
        if (inventoryService.isExistsForProduct(event.productId())) {
            log.info("Inventory already exists for product id - {} ", event.productId());
            return;
        }

        inventoryService.addInventory(event.productId(), event.quantity());
    }
}
