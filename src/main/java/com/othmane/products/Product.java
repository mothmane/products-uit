package com.othmane.products;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;
@Entity
@Data
public class Product {
    @Id
    private UUID id = UUID.randomUUID();
    private String label;
    private BigDecimal price;
    private Long quantity;
}
