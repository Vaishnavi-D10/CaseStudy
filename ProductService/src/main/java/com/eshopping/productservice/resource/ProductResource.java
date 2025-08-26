package com.eshopping.productservice.resource;

import com.eshopping.productservice.DTO.UserProfileDTO;
import com.eshopping.productservice.client.UserProfileClient;
import com.eshopping.productservice.entity.Product;
import com.eshopping.productservice.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/products")
public class ProductResource {

    @Autowired
    private ProductService productService;
    
    @Autowired
    private UserProfileClient userProfileClient;

    @PostMapping
    public ResponseEntity<String> addProduct(
            @RequestBody Product product,
            @RequestHeader("X-User-Email") String email) {

        UserProfileDTO user = userProfileClient.getUserByEmail(email);

        if (user == null || !"MERCHANT".equalsIgnoreCase(user.getRole())) {
            return ResponseEntity.status(403).body("Access denied: Only merchants can add products.");
        }

        productService.addProduct(product);
        return ResponseEntity.ok("Product added successfully");
    }



    @GetMapping("/all")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id) {
        Optional<Product> product = productService.getProductById(id);
        return product.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<Product> getProductByName(@PathVariable String name) {
        Optional<Product> product = productService.getProductByName(name);
        return product.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping
    public ResponseEntity<Product> updateProduct(@RequestBody Product product) {
        return ResponseEntity.ok(productService.updateProduct(product));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok("Product deleted successfully");
    }

    @GetMapping("/category/{category}")
    public List<Product> getProductsByCategory(@PathVariable String category) {
        return productService.getProductsByCategory(category);
    }

    @GetMapping("/type/{type}")
    public List<Product> getProductsByType(@PathVariable String type) {
        return productService.getProductsByType(type);
    }
}
