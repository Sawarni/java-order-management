package com.example.order_management.inventory.events;

import com.example.order_management.inventory.services.InventoryService;
import com.example.order_management.product.events.NewProductCreatedEvent;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class NewProductCreatedEventListenerTests {

    @Mock
    private InventoryService inventoryService;

    @InjectMocks
    private NewProductCreatedEventListener listener;

    @Test
    void createsInventoryAfterNewProductEventWhenMissing() {
        NewProductCreatedEvent event = new NewProductCreatedEvent(42L, 15);
        when(inventoryService.isExistsForProduct(42L)).thenReturn(false);

        listener.onNewProductCreated(event);

        verify(inventoryService).addInventory(42L, 15);
    }

    @Test
    void doesNotDuplicateInventoryWhenItAlreadyExists() {
        NewProductCreatedEvent event = new NewProductCreatedEvent(42L, 15);
        when(inventoryService.isExistsForProduct(42L)).thenReturn(true);

        listener.onNewProductCreated(event);

        verify(inventoryService, never()).addInventory(42L, 15);
    }
}
