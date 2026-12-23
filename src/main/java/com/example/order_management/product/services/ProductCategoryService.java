package com.example.order_management.product.services;

import com.example.order_management.product.dtos.ProductCategoryDto;

import java.util.List;

public interface ProductCategoryService {

    List<ProductCategoryDto> getAllCategories();

    ProductCategoryDto getCategoryById(Long id);
}
