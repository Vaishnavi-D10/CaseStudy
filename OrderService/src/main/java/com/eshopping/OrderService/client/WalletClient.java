package com.eshopping.OrderService.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "WalletService")
public interface WalletClient {

    @PutMapping("/ewallet/deduct/{customerId}")
    ResponseEntity<Boolean> deductAmount(@PathVariable("customerId") Long customerId,
                                         @RequestParam("amount") double amount);
}
