package com.example.order_management.inventory.services.impl;

import com.example.order_management.inventory.mapper.InventoryMapper;
import com.example.order_management.inventory.repositories.InventoryRepository;
import com.example.order_management.inventory.repositories.entities.Inventory;
import com.example.order_management.inventory.services.InventoryService;
import com.example.order_management.inventory.dtos.InventoryDto;
import jakarta.transaction.Transactional;
import io.micrometer.observation.annotation.Observed;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@AllArgsConstructor
@Service
public class InventoryServiceImpl implements InventoryService {

    private InventoryRepository inventoryRepository;
    private InventoryMapper inventoryMapper;
    @Override
    public List<InventoryDto> getAllInventories() {
        return  inventoryRepository.findAll().stream().map(inventoryMapper::toDto).toList();
    }

    @Override
    public InventoryDto getProductInventory(Long productId) {
        return inventoryRepository.findByProductId(productId)
                .map(inventoryMapper::toDto).orElse(null);
    }

    @Override
    @Transactional
    public InventoryDto reserveInventory(Long productId, Integer quantity) {
        var inventory =  inventoryRepository.findByProductId(productId).orElseThrow(()->
                new RuntimeException("inventory not found"));
        if(inventory.getQuantity() - inventory.getReservedQuantity() - quantity >= 0)
        {
            inventory.setReservedQuantity(inventory.getReservedQuantity() + quantity);
            var saved =  inventoryRepository.save(inventory);
            return inventoryMapper.toDto(saved);
        }
        throw new RuntimeException("Inventory cannot go negative");
    }

    @Override
    @Transactional
    public InventoryDto releaseInventory(Long productId, Integer quantity) {
        var inventory =  inventoryRepository.findByProductId(productId).orElseThrow(()->
                new RuntimeException("inventory not found"));
        if(inventory.getReservedQuantity() - quantity >= 0)
        {
            inventory.setReservedQuantity(inventory.getReservedQuantity() - quantity);
            var saved =  inventoryRepository.save(inventory);
            return inventoryMapper.toDto(saved);
        }
        throw new RuntimeException("Reserved Inventory cannot go negative");
    }

    @Override
    @Transactional
    @Observed(name = "inventory.add")
    public InventoryDto addInventory(Long productId, Integer quantity) {
        var inventory =  inventoryRepository.findByProductId(productId).
                orElse( new Inventory());
       if(inventory.getId() != null &&  inventory.getId() > 0)
       {
           inventory.setQuantity(inventory.getQuantity()+ quantity);
       }
       else
       {
           inventory.setProductId(productId);
           inventory.setQuantity(quantity);
           inventory.setReservedQuantity(0);
       }

       var saved =  inventoryRepository.save(inventory);
       return inventoryMapper.toDto(saved);

    }

    public Boolean isExistsForProduct(Long productId)
    {
        return inventoryRepository.findByProductId(productId).isPresent();
    }
}
