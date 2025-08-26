package com.eshopping.WalletService.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.eshopping.WalletService.pojo.Ewallet;
import com.eshopping.WalletService.pojo.Statement;
import com.eshopping.WalletService.repository.EwalletRepository;
import com.eshopping.WalletService.repository.StatementsRepository;
import com.eshopping.WalletService.exception.*;

@Service
public class EwalletServiceImpl implements EwalletService {
	@Autowired
	private EwalletRepository repo;

	@Autowired
	private StatementsRepository statementRepo;

	@Override
	public List<Ewallet> getWallets() {
		return repo.findAll();
	}

	@Override
	public Ewallet addWallet(Ewallet wallet) {
		return repo.save(wallet);
	}

	@Override
	public void addMoney(Ewallet wallet, double amount, String transactionRemarks) {
	    if (amount == 0) {
	        throw new InvalidAmountException("Amount must not be zero.");
	    }

	    if (amount < 0 && wallet.getCurrentBalance() + amount < 0) {
	        throw new InsufficientBalanceException("Insufficient balance for withdrawal.");
	    }

	    wallet.setCurrentBalance(wallet.getCurrentBalance() + amount);

	    Statement statement = new Statement();
	    statement.setTransactionType(amount > 0 ? "Deposit" : "Withdraw");
	    statement.setAmount(amount);
	    statement.setDateTime(LocalDateTime.now());
	    statement.setOrderId(0);
	    statement.setTransactionRemarks(transactionRemarks);
	    statement.setEwallet(wallet);

	    wallet.addStatement(statement);
	    repo.save(wallet);
	    statementRepo.save(statement);
	}


	@Override
	public void update(Ewallet wallet, double amount, String transactionRemarks, int orderId) {
		wallet.setCurrentBalance(wallet.getCurrentBalance() + amount);

		// Create a Statement entry
		Statement statement = new Statement();
		statement.setTransactionType(amount > 0 ? "Deposit" : "Withdraw");
		statement.setAmount(amount);
		statement.setDateTime(LocalDateTime.now());
		statement.setOrderId(orderId);
		statement.setTransactionRemarks(transactionRemarks);
		statement.setEwallet(wallet);

		wallet.addStatement(statement);
		repo.save(wallet);
		statementRepo.save(statement);
	}

	@Override
	public Ewallet getById(int id) {
	    return repo.findById(id).orElseThrow(() -> 
	        new WalletNotFoundException("Wallet with ID " + id + " not found"));
	}


	@Override
	public List<Statement> getStatementsById(int id) {
	    return repo.findById(id)
	        .map(Ewallet::getStatements)
	        .orElseThrow(() -> new StatementNotFoundException("Statements not found for wallet ID: " + id));
	}


	@Override
	public List<Statement> getStatements() {
		return statementRepo.findAll();
	}

	@Override
	public void deleteById(int id) {
		repo.deleteById(id);
	}

	public void addStatement(int ewalletId, Statement statement) {
		// Fetch the Ewallet object using the given ID
		Optional<Ewallet> ewalletOptional = repo.findById(ewalletId);

		if (ewalletOptional.isPresent()) {
			Ewallet ewallet = ewalletOptional.get();
			// Set the Ewallet in the statement
			statement.setEwallet(ewallet);

			statement.setDateTime(LocalDateTime.now());

			// Save the Statement
			statementRepo.save(statement);

			// You may want to update the wallet balance here, if necessary
			ewallet.setCurrentBalance(ewallet.getCurrentBalance() + statement.getAmount());
			repo.save(ewallet);
		}
	}
	
	@Override
	public boolean deductAmount(long customerId, double amount) {
	    Ewallet ewallet = repo.findByCustomerId(customerId)
	            .orElseThrow(() -> new RuntimeException("Ewallet not found for customer ID: " + customerId));

	    if (ewallet.getCurrentBalance() < amount) {
	        throw new RuntimeException("Insufficient balance");
	    }

	    ewallet.setCurrentBalance(ewallet.getCurrentBalance() - amount);

	    // Optional: Add statement entry
	    Statement statement = new Statement();
	    statement.setTransactionType("Withdraw");
	    statement.setAmount(-amount);
	    statement.setDateTime(LocalDateTime.now());
	    statement.setTransactionRemarks("Order Payment");
	    statement.setOrderId(0); // or actual orderId
	    statement.setEwallet(ewallet);
	    statementRepo.save(statement);

	    repo.save(ewallet);
	    return true;
	}


}
