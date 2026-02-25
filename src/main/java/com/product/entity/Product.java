package com.product.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "products", indexes = {
    @Index(name = "idx_product_name", columnList = "name"),
    @Index(name = "idx_product_keywords", columnList = "keywords")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 255)
    private String name;
    
    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;
    
    @Column(nullable = false, columnDefinition = "TEXT")
    private String keywords; // Comma-separated keywords for searching
    
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @OrderBy("specKey ASC")
    private List<Specification> specifications = new ArrayList<>();
    
    // Helper method to add specification
    public void addSpecification(Specification spec) {
        specifications.add(spec);
        spec.setProduct(this);
    }
    
    // Helper method to remove specification
    public void removeSpecification(Specification spec) {
        specifications.remove(spec);
        spec.setProduct(null);
    }
    
    // Helper method to get keywords as Set
    public Set<String> getKeywordsSet() {
        Set<String> keywordSet = new HashSet<>();
        if (keywords != null && !keywords.trim().isEmpty()) {
            String[] parts = keywords.split(",");
            for (String part : parts) {
                String trimmed = part.trim();
                if (!trimmed.isEmpty()) {
                    keywordSet.add(trimmed.toLowerCase());
                }
            }
        }
        return keywordSet;
    }
}
