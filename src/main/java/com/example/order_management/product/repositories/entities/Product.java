package com.example.order_management.product.repositories.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="product")
@Getter
@Setter
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="name", nullable = false,length = 150)
    @Size(max = 150, message = "Name cannot be more than 150 characters.")
    @NotBlank
    private String name;

    @Column(name="description", columnDefinition = "TEXT")
    private String description;

    @Size(max = 50, message = "SKU cannot be more than 50 characters.")
    @NotBlank
    private String sku;

    @NotNull
    @Column(name = "price" , precision = 10, scale = 2)
    private BigDecimal price;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "category_id")
    private  ProductCategory productCategory;

    @Column(name = "created_at", insertable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;








}
