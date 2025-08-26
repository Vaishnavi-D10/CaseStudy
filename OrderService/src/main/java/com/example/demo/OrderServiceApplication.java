package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {"com.eshopping.OrderService", "com.example.demo"})
@EntityScan(basePackages = "com.eshopping.OrderService.entity")
@EnableJpaRepositories(basePackages = "com.eshopping.OrderService.repository")
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.eshopping.OrderService.client")
public class OrderServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrderServiceApplication.class, args);
	}

}
