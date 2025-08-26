// ProductResourceTest.java

package com.eshopping.main;

import com.eshopping.productservice.entity.Product;
import com.eshopping.productservice.resource.ProductResource;
import com.eshopping.productservice.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductResourceTest {

    @InjectMocks
    private ProductResource productResource;

    @Mock
    private ProductService productService;

    private Product mockProduct;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockProduct = new Product();
        mockProduct.setProductId(1);
        mockProduct.setProductName("Laptop");
        mockProduct.setCategory("Electronics");
        mockProduct.setProductType("Gadget");
    }

//    @Test
//    void testAddProduct() {
//        doNothing().when(productService).addProduct(any(Product.class));
//        
//        String email = "merchant@example.com"; // You can set any test email here
//        
//        ResponseEntity<String> response = productResource.addProduct(mockProduct, email);
//        
//        assertEquals(200, response.getStatusCodeValue());
//        assertEquals("Product added successfully", response.getBody());
//    }

    @Test
    void testGetAllProducts() {
        when(productService.getAllProducts()).thenReturn(List.of(mockProduct));
        List<Product> products = productResource.getAllProducts();
        assertEquals(1, products.size());
    }

    @Test
    void testGetProductByIdFound() {
        when(productService.getProductById(1)).thenReturn(Optional.of(mockProduct));
        ResponseEntity<Product> response = productResource.getProductById(1);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(mockProduct, response.getBody());
    }

    @Test
    void testGetProductByIdNotFound() {
        when(productService.getProductById(2)).thenReturn(Optional.empty());
        ResponseEntity<Product> response = productResource.getProductById(2);
        assertEquals(404, response.getStatusCodeValue());
    }

    @Test
    void testGetProductByName() {
        when(productService.getProductByName("Laptop")).thenReturn(Optional.of(mockProduct));
        ResponseEntity<Product> response = productResource.getProductByName("Laptop");
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Laptop", response.getBody().getProductName());
    }

    @Test
    void testUpdateProduct() {
        when(productService.updateProduct(any(Product.class))).thenReturn(mockProduct);
        ResponseEntity<Product> response = productResource.updateProduct(mockProduct);
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    void testDeleteProduct() {
        doNothing().when(productService).deleteProduct(1);
        ResponseEntity<String> response = productResource.deleteProduct(1);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Product deleted successfully", response.getBody());
    }

    @Test
    void testGetProductsByCategory() {
        when(productService.getProductsByCategory("Electronics")).thenReturn(List.of(mockProduct));
        List<Product> list = productResource.getProductsByCategory("Electronics");
        assertEquals(1, list.size());
    }

    @Test
    void testGetProductsByType() {
        when(productService.getProductsByType("Gadget")).thenReturn(List.of(mockProduct));
        List<Product> list = productResource.getProductsByType("Gadget");
        assertEquals(1, list.size());
    }
}
