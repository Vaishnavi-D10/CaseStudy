package com.eshopping.productservice.service;

import com.eshopping.productservice.entity.Product;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    void addProduct(Product product);
    List<Product> getAllProducts();
    Optional<Product> getProductById(int id);
    Optional<Product> getProductByName(String name);
    Product updateProduct(Product product);
    void deleteProduct(int id);
    List<Product> getProductsByCategory(String category);
    List<Product> getProductsByType(String type);
}
