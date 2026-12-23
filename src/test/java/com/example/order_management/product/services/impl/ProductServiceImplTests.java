package com.example.order_management.product.services.impl;

import com.example.order_management.product.dtos.ProductDto;
import com.example.order_management.product.events.NewProductCreatedEvent;
import com.example.order_management.product.mapper.ProductMapper;
import com.example.order_management.product.repositories.ProductRepository;
import com.example.order_management.product.repositories.entities.Product;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTests {

    @Mock
    private ProductMapper productMapper;

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ApplicationEventPublisher eventPublisher;

    @InjectMocks
    private ProductServiceImpl productService;

    @Test
    void saveProductCreatesEntityAndPublishesInventoryEvent() {
        ProductDto request = productDto(null, 12);
        Product unsaved = new Product();
        Product saved = new Product();
        saved.setId(42L);
        ProductDto response = productDto(42L, 12);

        when(productMapper.toEntity(request)).thenReturn(unsaved);
        when(productRepository.save(unsaved)).thenReturn(saved);
        when(productMapper.toDto(saved)).thenReturn(response);

        ProductDto result = productService.saveProduct(request);

        assertEquals(response, result);
        ArgumentCaptor<NewProductCreatedEvent> eventCaptor =
                ArgumentCaptor.forClass(NewProductCreatedEvent.class);
        verify(eventPublisher).publishEvent(eventCaptor.capture());
        assertEquals(42L, eventCaptor.getValue().productId());
        assertEquals(12, eventCaptor.getValue().quantity());
    }

    @Test
    void saveProductUpdatesExistingEntityWithoutPublishingEvent() {
        ProductDto request = productDto(42L, 12);
        Product existing = new Product();
        existing.setId(42L);
        ProductDto response = productDto(42L, 12);

        when(productMapper.toEntity(request)).thenReturn(existing);
        when(productRepository.save(existing)).thenReturn(existing);
        when(productMapper.toDto(existing)).thenReturn(response);

        ProductDto result = productService.saveProduct(request);

        assertEquals(response, result);
        verify(eventPublisher, never()).publishEvent(
                org.mockito.ArgumentMatchers.any(NewProductCreatedEvent.class));
    }

    @Test
    void getAllProductsMapsEveryProduct() {
        Product product = new Product();
        product.setId(1L);
        ProductDto dto = productDto(1L, 5);

        when(productRepository.findAll()).thenReturn(List.of(product));
        when(productMapper.toDto(product)).thenReturn(dto);

        List<ProductDto> result = productService.getAllProducts();

        assertEquals(List.of(dto), result);
    }

    @Test
    void getProductByIdReturnsProduct() {
        Product product = new Product();
        product.setId(42L);
        ProductDto dto = productDto(42L, 5);

        when(productRepository.findById(42L)).thenReturn(Optional.of(product));
        when(productMapper.toDto(product)).thenReturn(dto);

        ProductDto result = productService.getProductById(42L);

        assertNotNull(result);
        assertEquals(dto, result);
    }

    @Test
    void getProductByIdReturnsNullWhenMissing() {
        when(productRepository.findById(999L)).thenReturn(Optional.empty());

        assertNull(productService.getProductById(999L));
    }

    private static ProductDto productDto(Long id, int availableQuantity) {
        return new ProductDto(
                id,
                "Test product",
                "Description",
                "SKU-001",
                new BigDecimal("19.99"),
                null,
                null,
                null,
                availableQuantity
        );
    }
}
