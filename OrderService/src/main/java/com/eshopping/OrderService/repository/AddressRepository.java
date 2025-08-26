package com.eshopping.OrderService.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eshopping.OrderService.entity.Address;

@Repository
public interface AddressRepository extends JpaRepository<Address, Integer>{
	List<Address> findByCustomerId(int customerId);
}
