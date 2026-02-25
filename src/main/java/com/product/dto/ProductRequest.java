package com.product.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {
    
    @NotBlank(message = "Product name is required")
    @Size(max = 255, message = "Product name must not exceed 255 characters")
    private String name;
    
    @NotBlank(message = "Product description is required")
    private String description;
    
    @NotBlank(message = "Keywords are required")
    @Size(max = 1000, message = "Keywords must not exceed 1000 characters")
    private String keywords; // Comma-separated keywords
    
    @NotNull(message = "Specifications are required")
    @Size(min = 1, max = 200, message = "Product must have between 1 and 200 specifications")
    @Valid
    private List<SpecificationRequest> specifications;
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SpecificationRequest {
        
        @NotBlank(message = "Specification key is required")
        @Size(max = 255, message = "Specification key must not exceed 255 characters")
        private String key;
        
        @NotBlank(message = "Specification value is required")
        @Size(max = 1000, message = "Specification value must not exceed 1000 characters")
        private String value;
    }
}
