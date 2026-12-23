package com.example.order_management.product.services;

import com.example.order_management.product.dtos.ProductDto;

import java.util.List;

public interface ProductService {
    ProductDto saveProduct(ProductDto product);
    List<ProductDto>  getAllProducts();
    ProductDto getProductById(Long id);
}
