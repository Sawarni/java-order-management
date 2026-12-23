package com.example.order_management.inventory.repositories.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigInteger;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name="inventory")
@NoArgsConstructor
@AllArgsConstructor
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="product_id")

    private Long productId;

    @Column(name = "quantity", nullable = false)

    private Integer quantity = 0;

    @Column(name="reserved_quantity", nullable = false)
    private Integer reservedQuantity = 0;

    @Column(
            name = "last_updated",
            insertable = false
    )
    private LocalDateTime lastUpdated;



}
