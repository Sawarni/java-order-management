package com.example.order_management.product.mapper;

import com.example.order_management.product.dtos.ProductDto;
import com.example.order_management.product.repositories.entities.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
uses = {ProductCategoryMapper.class},
unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface ProductMapper {

    @Mapping(target = "availableQuantity", ignore = true)
    ProductDto toDto(Product product);
    Product toEntity(ProductDto productDto);
}
