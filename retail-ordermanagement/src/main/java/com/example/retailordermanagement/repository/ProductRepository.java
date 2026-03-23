package com.example.retailordermanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import com.example.retailordermanagement.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {


    Optional<Product> findByProductCode(String productCode);

    List<Product> findByCategoryId(Long categoryId);

    List<Product> findByIsActiveTrue();

    List<Product> findByNameContainingIgnoreCase(String keyword);
}
