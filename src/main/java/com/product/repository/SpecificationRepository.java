package com.product.repository;

import com.product.entity.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SpecificationRepository extends JpaRepository<Specification, Long> {
    
    List<Specification> findByProductId(Long productId);
    
    Optional<Specification> findByProductIdAndSpecKey(Long productId, String specKey);
    
    void deleteByProductId(Long productId);
}
