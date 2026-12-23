package com.example.order_management.product.mapper;

import com.example.order_management.product.dtos.ProductCategoryDto;
import com.example.order_management.product.repositories.entities.ProductCategory;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductCategoryMapper {
    // Entity -> DTO
    ProductCategoryDto toDto(ProductCategory entity);

    // DTO -> Entity
    @Mapping(target = "products", ignore = true)
    ProductCategory toEntity(ProductCategoryDto dto);
}
