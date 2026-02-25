package com.product.repository;

import com.product.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    Optional<Product> findByName(String name);
    
    // Search by keywords (case-insensitive)
    @Query("SELECT p FROM Product p WHERE LOWER(p.keywords) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Product> searchByKeyword(@Param("keyword") String keyword);
    
    // Search by name (case-insensitive)
    @Query("SELECT p FROM Product p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Product> searchByName(@Param("name") String name);
    
    // Search by specification key or value
    @Query("SELECT DISTINCT p FROM Product p JOIN p.specifications s " +
           "WHERE LOWER(s.specKey) LIKE LOWER(CONCAT('%', :searchTerm, '%')) " +
           "OR LOWER(s.specValue) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<Product> searchBySpecification(@Param("searchTerm") String searchTerm);
}
