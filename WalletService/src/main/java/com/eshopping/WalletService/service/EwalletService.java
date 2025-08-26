package com.eshopping.WalletService.service;

import java.util.List;

import com.eshopping.WalletService.pojo.Ewallet;
import com.eshopping.WalletService.pojo.Statement;

public interface EwalletService {
	List<Ewallet> getWallets();

	Ewallet addWallet(Ewallet wallet);

	void addMoney(Ewallet wallet, double amount, String transactionRemarks);

	void update(Ewallet wallet, double amount, String transactionRemarks, int orderId);

	Ewallet getById(int id);

	List<Statement> getStatementsById(int id);

	List<Statement> getStatements();

	void deleteById(int id);
	
	boolean deductAmount(long customerId, double amount);
}
