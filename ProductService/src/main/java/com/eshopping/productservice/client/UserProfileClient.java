package com.eshopping.productservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import com.eshopping.productservice.DTO.UserProfileDTO;

@FeignClient(name = "PROFILESERVICE")
public interface UserProfileClient {
    @GetMapping("/userprofile/email/{email}")
    UserProfileDTO getUserByEmail(@PathVariable("email") String email);
}
