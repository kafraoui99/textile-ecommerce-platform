package com.textile.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 255)
    private String name;
    
    @Column(length = 1000)
    private String description;
    
    @Column(nullable = false)
    private BigDecimal price;
    
    @Column(nullable = false)
    private Integer stock;
    
    @Column(nullable = false)
    private String category;
    
    @Column(nullable = false, columnDefinition = "BOOLEAN DEFAULT true")
    private Boolean active = true;
    
    public boolean isAvailable(Integer quantity) {
        return this.stock >= quantity;
    }
    
    public void decreaseStock(Integer quantity) {
        if (!isAvailable(quantity)) {
            throw new IllegalArgumentException("Insufficient stock");
        }
        this.stock -= quantity;
    }
}