package com.eshopping.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {"com.eshopping.productservice", "com.example.main"})
@EntityScan(basePackages = "com.eshopping.productservice.entity")
@EnableJpaRepositories(basePackages = "com.eshopping.productservice.repository")
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.eshopping.productservice.client")
@EnableAspectJAutoProxy
public class ProductServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProductServiceApplication.class, args);
	}

}
