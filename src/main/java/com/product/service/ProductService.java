package com.product.service;

import com.product.dto.ProductRequest;
import com.product.dto.ProductResponse;
import com.product.entity.Product;
import com.product.entity.Specification;
import com.product.exception.BusinessException;
import com.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {
    
    private final ProductRepository productRepository;
    
    @Value("${product.max-specifications:200}")
    private int maxSpecifications;
    
    @Transactional
    public ProductResponse addProduct(ProductRequest request) {
        log.info("Adding product: {}", request.getName());
        
        // Validate number of specifications
        if (request.getSpecifications().size() > maxSpecifications) {
            throw new BusinessException(
                String.format("Maximum %d specifications allowed per product. Provided: %d",
                    maxSpecifications, request.getSpecifications().size()));
        }
        
        // Check for duplicate specification keys
        Set<String> specKeys = request.getSpecifications().stream()
            .map(ProductRequest.SpecificationRequest::getKey)
            .collect(Collectors.toSet());
        
        if (specKeys.size() != request.getSpecifications().size()) {
            throw new BusinessException("Duplicate specification keys are not allowed");
        }
        
        // Create product entity
        Product product = new Product();
        product.setName(request.getName().trim());
        product.setDescription(request.getDescription().trim());
        product.setKeywords(request.getKeywords().trim());
        
        // Add specifications
        for (ProductRequest.SpecificationRequest specRequest : request.getSpecifications()) {
            Specification specification = new Specification();
            specification.setSpecKey(specRequest.getKey().trim());
            specification.setSpecValue(specRequest.getValue().trim());
            product.addSpecification(specification);
        }
        
        // Save product (cascade will save specifications)
        product = productRepository.save(product);
        
        log.info("Product saved successfully with ID: {} and {} specifications",
            product.getId(), product.getSpecifications().size());
        
        return buildProductResponse(product);
    }
    
    public ProductResponse getProduct(Long productId) {
        Product product = productRepository.findById(productId)
            .orElseThrow(() -> new BusinessException("Product not found with ID: " + productId));
        
        return buildProductResponse(product);
    }
    
    public List<ProductResponse> getAllProducts() {
        List<Product> products = productRepository.findAll();
        return products.stream()
            .map(this::buildProductResponse)
            .collect(Collectors.toList());
    }
    
    public List<ProductResponse> searchProducts(String searchTerm) {
        List<Product> products = productRepository.searchByKeyword(searchTerm);
        products.addAll(productRepository.searchByName(searchTerm));
        products.addAll(productRepository.searchBySpecification(searchTerm));
        
        // Remove duplicates
        return products.stream()
            .distinct()
            .map(this::buildProductResponse)
            .collect(Collectors.toList());
    }
    
    private ProductResponse buildProductResponse(Product product) {
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setDescription(product.getDescription());
        response.setKeywords(product.getKeywords());
        
        // Convert specifications
        List<ProductResponse.SpecificationResponse> specResponses = product.getSpecifications()
            .stream()
            .map(spec -> new ProductResponse.SpecificationResponse(
                spec.getId(),
                spec.getSpecKey(),
                spec.getSpecValue()
            ))
            .collect(Collectors.toList());
        
        response.setSpecifications(specResponses);
        response.setSpecificationCount(specResponses.size());
        
        return response;
    }
}
