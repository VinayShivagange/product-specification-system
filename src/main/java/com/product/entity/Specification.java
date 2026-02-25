package com.product.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "specifications", 
    indexes = {
        @Index(name = "idx_spec_product", columnList = "product_id"),
        @Index(name = "idx_spec_key", columnList = "spec_key")
    },
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_product_spec_key",
            columnNames = {"product_id", "spec_key"}
        )
    }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Specification {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "spec_key", nullable = false, length = 255)
    private String specKey; // e.g., "Android", "Screen Size", "CPU", "RAM"
    
    @Column(name = "spec_value", nullable = false, columnDefinition = "TEXT")
    private String specValue; // e.g., "16", "5.5 inch", "Tensor G3", "8 GB"
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
}
