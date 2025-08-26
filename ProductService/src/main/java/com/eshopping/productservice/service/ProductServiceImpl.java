package com.eshopping.productservice.service;

import com.eshopping.productservice.client.UserProfileClient;
import com.eshopping.productservice.entity.Product;
import com.eshopping.productservice.exception.*;
import com.eshopping.productservice.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;
    
    @Autowired
    private UserProfileClient userProfileClient;


    @Override
    public void addProduct(Product product) {
        if (product.getProductName() == null || product.getProductName().isBlank()) {
            throw new InvalidProductDataException("Product name cannot be null or empty.");
        }
        productRepository.findByProductName(product.getProductName()).ifPresent(p -> {
            throw new ProductAlreadyExistsException("Product with name '" + product.getProductName() + "' already exists.");
        });
        productRepository.save(product);
    }
    
    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Optional<Product> getProductById(int id) {
        return productRepository.findById(id).or(() -> {
            throw new ProductNotFoundException("Product with ID " + id + " not found.");
        });
    }

    @Override
    public Optional<Product> getProductByName(String name) {
        return productRepository.findByProductName(name);
    }

    @Override
    public Product updateProduct(Product product) {
        if (!productRepository.existsById(product.getProductId())) {
            throw new ProductNotFoundException("Cannot update. Product with ID " + product.getProductId() + " does not exist.");
        }
        return productRepository.save(product);
    }

    @Override
    public void deleteProduct(int id) {
        if (!productRepository.existsById(id)) {
            throw new ProductNotFoundException("Cannot delete. Product with ID " + id + " does not exist.");
        }
        try {
            productRepository.deleteById(id);
        } catch (Exception e) {
            throw new ProductDeletionException("Failed to delete product with ID " + id);
        }
    }

    @Override
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    @Override
    public List<Product> getProductsByType(String type) {
        return productRepository.findByProductType(type);
    }
}