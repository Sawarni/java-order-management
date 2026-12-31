package com.example.order_management.product.services.impl;

import com.example.order_management.product.dtos.ProductDto;
import com.example.order_management.product.events.NewProductCreatedEvent;
import com.example.order_management.product.mapper.ProductMapper;
import com.example.order_management.product.repositories.ProductRepository;
import com.example.order_management.product.services.ProductService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import io.micrometer.observation.annotation.Observed;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {

    private ProductMapper productMapper;
    private ProductRepository productRepository;
    private ApplicationEventPublisher eventPublisher;
    @Override
    @Transactional
    @Observed(name = "product.save")
    public ProductDto saveProduct(ProductDto productDto) {
        var product = productMapper.toEntity(productDto);
        boolean newProduct = productDto.id() == null || productDto.id() == 0;
        if(newProduct)
        {
            product.setId(null);
        }
        var saved = productRepository.save(product);
        if(newProduct)
        {
            //code to raise event for inventory update.
            eventPublisher.publishEvent(new NewProductCreatedEvent(saved.getId(),productDto.availableQuantity()));
        }
        return productMapper.toDto(saved);
    }

    @Override
    public List<ProductDto> getAllProducts() {
        return productRepository.findAll().stream().map(productMapper::toDto).toList();
    }

    @Override
    public ProductDto getProductById(Long id) {
        return productRepository.findById(id).map(productMapper::toDto)
                .orElse(null);
    }
}
