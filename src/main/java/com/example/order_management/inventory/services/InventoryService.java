package com.example.order_management.inventory.services;

import com.example.order_management.inventory.dtos.InventoryDto;

import java.util.List;


public interface InventoryService {
    List<InventoryDto> getAllInventories();
    InventoryDto getProductInventory(Long productId);
    InventoryDto reserveInventory(Long productId, Integer quantity);
    InventoryDto releaseInventory (Long productId, Integer quantity);
    InventoryDto addInventory (Long productId, Integer quantity);
    Boolean isExistsForProduct(Long productId);

}
