package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@SpringBootApplication
@ComponentScan(basePackages = {
	    "com.eshopping.UserProfileService",
	    "com.example.demo"
	})
@EntityScan(basePackages = "com.eshopping.UserProfileService.pojo")
@EnableJpaRepositories(basePackages = "com.eshopping.UserProfileService.repository")
@EnableDiscoveryClient
//@EnableAspectJAutoProxy
public class ProfileServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProfileServiceApplication.class, args);
	}

	
}
