package com.example.order_management.product.repositories.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name="category")
public class ProductCategory {

    @Id
    private Long id;

    @NotBlank
    @Size(max = 100, message = "Category name must be less than 100 characters.")
    private String name;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name="created_at", insertable = false)
    private LocalDateTime createdAt;

    @OneToMany(targetEntity = Product.class,
            mappedBy = "productCategory",
            fetch = FetchType.LAZY,
            cascade = CascadeType.ALL)
    private List<Product> products = new ArrayList<>();


}
