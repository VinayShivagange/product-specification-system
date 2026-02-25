package com.product.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {
    private Long id;
    private String name;
    private String description;
    private String keywords;
    private List<SpecificationResponse> specifications;
    private Integer specificationCount;
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SpecificationResponse {
        private Long id;
        private String key;
        private String value;
    }
}
