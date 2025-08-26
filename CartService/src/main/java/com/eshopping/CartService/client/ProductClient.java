package com.eshopping.CartService.client;

import com.eshopping.CartService.DTO.ProductDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.ResponseEntity;

@FeignClient(name = "PRODUCTSERVICE") // Match with application name in Eureka/Discovery
public interface ProductClient {

    @GetMapping("/products/{id}")
    ResponseEntity<ProductDTO> getProductById(@PathVariable("id") int productId);
}
