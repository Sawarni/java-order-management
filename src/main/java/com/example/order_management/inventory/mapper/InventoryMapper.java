package com.example.order_management.inventory.mapper;
import com.example.order_management.inventory.repositories.entities.Inventory;
import com.example.order_management.inventory.dtos.InventoryDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface InventoryMapper {

    @Mapping(
            target = "availableQuantity",
            expression = "java(inventory.getQuantity() - inventory.getReservedQuantity())"
    )
    InventoryDto toDto(Inventory inventory);

    Inventory toEntity(InventoryDto inventoryDto);
}
