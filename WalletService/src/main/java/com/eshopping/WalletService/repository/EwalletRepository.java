package com.eshopping.WalletService.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eshopping.WalletService.pojo.Ewallet;
import java.util.Optional;

@Repository
public interface EwalletRepository extends JpaRepository<Ewallet, Integer> {
	Optional<Ewallet> findByCustomerId(long customerId);
}
