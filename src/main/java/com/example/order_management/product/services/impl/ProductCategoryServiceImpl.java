package com.example.order_management.product.services.impl;

import com.example.order_management.product.dtos.ProductCategoryDto;
import com.example.order_management.product.mapper.ProductCategoryMapper;
import com.example.order_management.product.repositories.ProductCategoryRepository;
import com.example.order_management.product.services.ProductCategoryService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductCategoryServiceImpl implements ProductCategoryService {

    private ProductCategoryRepository productCategoryRepository;
private ProductCategoryMapper productCategoryMapper;

    @Override
    public List<ProductCategoryDto> getAllCategories() {
        return productCategoryRepository.findAll().stream().map(productCategoryMapper::toDto).toList();
    }

    @Override
    public ProductCategoryDto getCategoryById(Long id) {
       return productCategoryRepository.findById(id).map(productCategoryMapper::toDto)
               .orElseThrow(()-> new RuntimeException(String.format("Product category by id %s not found", id)));
    }
}
