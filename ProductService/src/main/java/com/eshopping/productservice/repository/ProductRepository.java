package com.eshopping.productservice.repository;

import com.eshopping.productservice.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
    Optional<Product> findByProductName(String name);
    List<Product> findByCategory(String category);
    List<Product> findByProductType(String type);
}