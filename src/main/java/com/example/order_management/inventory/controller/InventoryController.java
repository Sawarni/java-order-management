package com.example.order_management.inventory.controller;

import com.example.order_management.inventory.services.InventoryService;
import com.example.order_management.inventory.dtos.InventoryDto;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
public class InventoryController {
    private InventoryService inventoryService;
    @GetMapping("/inventory")
    public ResponseEntity<List<InventoryDto>> getAllInventory()
    {
        var result = inventoryService.getAllInventories();
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @GetMapping("/inventory/{productId}")
    public ResponseEntity<InventoryDto> getInventoryByProduct(@PathVariable Long productId)
    {
        var result = inventoryService.getProductInventory(productId);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PutMapping("/inventory/{productId}/reserve/{quantity}")
    public ResponseEntity<InventoryDto> reserveInventoryForProduct(@PathVariable Long productId, @PathVariable Integer quantity)
    {
        if(productId <= 0 || quantity<=0)
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

        var result = inventoryService.reserveInventory(productId,quantity);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PutMapping("/inventory/{productId}/release/{quantity}")
    public ResponseEntity<InventoryDto> releaseInventoryForProduct(@PathVariable Long productId, @PathVariable Integer quantity)
    {
        if(productId <= 0 || quantity<=0)
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

        var result = inventoryService.releaseInventory(productId,quantity);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping("/inventory")
    public ResponseEntity<InventoryDto> saveInventoryForProduct(@Valid @RequestBody InventoryDto inventory)
    {
        var result = inventoryService.addInventory(inventory.productId(), inventory.quantity());
        return new ResponseEntity<>(result, HttpStatus.OK);
    }


}
