package com.eshopping.WalletService.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eshopping.WalletService.pojo.Statement;

@Repository
public interface StatementsRepository extends JpaRepository<Statement, Integer> {

}
