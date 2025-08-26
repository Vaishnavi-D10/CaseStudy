package com.eshopping.OrderService.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//import com.eshopping.CartService.entity.Cart;
import com.eshopping.OrderService.DTO.CartDTO;


@FeignClient(name = "CARTSERVICE") 
public interface CartClient {
	@GetMapping("/cart/by-customer/{customerId}")
	CartDTO getCartByCustomerId(@PathVariable("customerId") int customerId);
}