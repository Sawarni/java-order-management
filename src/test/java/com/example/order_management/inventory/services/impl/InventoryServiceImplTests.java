package com.example.order_management.inventory.services.impl;

import com.example.order_management.inventory.dtos.InventoryDto;
import com.example.order_management.inventory.mapper.InventoryMapper;
import com.example.order_management.inventory.repositories.InventoryRepository;
import com.example.order_management.inventory.repositories.entities.Inventory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class InventoryServiceImplTests {

    @Mock
    private InventoryRepository inventoryRepository;

    @Mock
    private InventoryMapper inventoryMapper;

    @InjectMocks
    private InventoryServiceImpl inventoryService;

    @Test
    void getAllInventoriesMapsEveryInventory() {
        Inventory inventory = inventory(1L, 100L, 10, 2);
        InventoryDto dto = inventoryDto(100L, 10, 2);

        when(inventoryRepository.findAll()).thenReturn(List.of(inventory));
        when(inventoryMapper.toDto(inventory)).thenReturn(dto);

        List<InventoryDto> result = inventoryService.getAllInventories();

        assertEquals(List.of(dto), result);
    }

    @Test
    void reserveInventoryIncreasesReservedQuantity() {
        Inventory inventory = inventory(1L, 100L, 10, 2);
        InventoryDto dto = inventoryDto(100L, 10, 5);

        when(inventoryRepository.findByProductId(100L)).thenReturn(Optional.of(inventory));
        when(inventoryRepository.save(inventory)).thenReturn(inventory);
        when(inventoryMapper.toDto(inventory)).thenReturn(dto);

        InventoryDto result = inventoryService.reserveInventory(100L, 3);

        assertEquals(5, inventory.getReservedQuantity());
        assertEquals(dto, result);
        verify(inventoryRepository).save(inventory);
    }

    @Test
    void reserveInventoryRejectsAvailableQuantityExceeded() {
        Inventory inventory = inventory(1L, 100L, 10, 8);
        when(inventoryRepository.findByProductId(100L)).thenReturn(Optional.of(inventory));

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> inventoryService.reserveInventory(100L, 3));

        assertEquals("Inventory cannot go negative", exception.getMessage());
    }

    @Test
    void reserveInventoryRejectsMissingInventory() {
        when(inventoryRepository.findByProductId(100L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> inventoryService.reserveInventory(100L, 1));

        assertEquals("inventory not found", exception.getMessage());
    }

    @Test
    void releaseInventoryDecreasesReservedQuantity() {
        Inventory inventory = inventory(1L, 100L, 10, 5);
        InventoryDto dto = inventoryDto(100L, 10, 2);

        when(inventoryRepository.findByProductId(100L)).thenReturn(Optional.of(inventory));
        when(inventoryRepository.save(inventory)).thenReturn(inventory);
        when(inventoryMapper.toDto(inventory)).thenReturn(dto);

        InventoryDto result = inventoryService.releaseInventory(100L, 3);

        assertEquals(2, inventory.getReservedQuantity());
        assertEquals(dto, result);
    }

    @Test
    void releaseInventoryRejectsMoreThanReservedQuantity() {
        Inventory inventory = inventory(1L, 100L, 10, 2);
        when(inventoryRepository.findByProductId(100L)).thenReturn(Optional.of(inventory));

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> inventoryService.releaseInventory(100L, 3));

        assertEquals("Reserved Inventory cannot go negative", exception.getMessage());
    }

    @Test
    void addInventoryCreatesNewInventory() {
        InventoryDto dto = inventoryDto(100L, 8, 0);
        Inventory saved = inventory(1L, 100L, 8, 0);

        when(inventoryRepository.findByProductId(100L)).thenReturn(Optional.empty());
        when(inventoryRepository.save(org.mockito.ArgumentMatchers.any(Inventory.class)))
                .thenReturn(saved);
        when(inventoryMapper.toDto(saved)).thenReturn(dto);

        InventoryDto result = inventoryService.addInventory(100L, 8);

        assertEquals(dto, result);
    }

    @Test
    void addInventoryIncreasesExistingQuantity() {
        Inventory inventory = inventory(1L, 100L, 10, 2);
        InventoryDto dto = inventoryDto(100L, 15, 2);

        when(inventoryRepository.findByProductId(100L)).thenReturn(Optional.of(inventory));
        when(inventoryRepository.save(inventory)).thenReturn(inventory);
        when(inventoryMapper.toDto(inventory)).thenReturn(dto);

        InventoryDto result = inventoryService.addInventory(100L, 5);

        assertEquals(15, inventory.getQuantity());
        assertEquals(dto, result);
    }

    private static Inventory inventory(Long id, Long productId, Integer quantity,
                                       Integer reservedQuantity) {
        Inventory inventory = new Inventory();
        inventory.setId(id);
        inventory.setProductId(productId);
        inventory.setQuantity(quantity);
        inventory.setReservedQuantity(reservedQuantity);
        return inventory;
    }

    private static InventoryDto inventoryDto(Long productId, Integer quantity,
                                             Integer reservedQuantity) {
        return new InventoryDto(1L, productId, quantity, reservedQuantity,
                quantity - reservedQuantity, null);
    }
}
