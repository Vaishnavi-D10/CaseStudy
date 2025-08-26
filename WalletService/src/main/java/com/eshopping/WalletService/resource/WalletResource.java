package com.eshopping.WalletService.resource;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.eshopping.WalletService.pojo.Ewallet;
import com.eshopping.WalletService.pojo.Statement;
import com.eshopping.WalletService.service.EwalletService;
import com.eshopping.WalletService.exception.*;


@RestController
@RequestMapping("/ewallet")
public class WalletResource {
	String Deposit = "Deposit";
	String Withdraw = "Withdraw";

	@Autowired
	private EwalletService service;

//    @PostMapping("/addWallet")
//    public void addNewWallet(@RequestBody Ewallet wallet) {
//        service.addWallet(wallet);
//    }

	@PostMapping("/addWallet")
	public ResponseEntity<String> addNewWallet(@RequestBody Ewallet wallet) {
		service.addWallet(wallet);
		return ResponseEntity.status(HttpStatus.CREATED).body("Wallet created successfully");
	}

	@GetMapping("/getAll")
	public ResponseEntity<List<Ewallet>> getAllWallets() {
		return ResponseEntity.ok(service.getWallets());
	}

	@GetMapping("/getById/{id}")
	public double getById(@PathVariable int id) {
		return service.getById(id).getCurrentBalance();
	}

	@PostMapping("/addMoney/{id}/{amount}")
	public ResponseEntity<Ewallet> addMoney(@PathVariable int id, @PathVariable double amount) {
		Ewallet wallet = service.getById(id);
		service.addMoney(wallet, amount, "Deposit");
		return ResponseEntity.ok(wallet);
	}

	@PostMapping("/payMoney/{id}/{amount}")
	public ResponseEntity<Ewallet> payMoney(@PathVariable int id, @PathVariable double amount) {
	    Ewallet wallet = service.getById(id);

	    if (wallet == null) {
	        throw new WalletNotFoundException("Wallet with ID " + id + " not found");
	    }

	    if (amount <= 0) {
	        throw new InvalidAmountException("Withdrawal amount must be greater than zero");
	    }

	    if (wallet.getCurrentBalance() < amount) {
	        throw new InsufficientBalanceException("Insufficient balance for withdrawal");
	    }

	    service.addMoney(wallet, -amount, "Withdraw");
	    return ResponseEntity.ok(wallet);
	}


	@GetMapping("/getStatements/{id}")
	public ResponseEntity<List<Statement>> getStatementsById(@PathVariable int id) {
		return ResponseEntity.ok(service.getStatementsById(id));
	}

	@GetMapping("/getStatements")
	public ResponseEntity<List<Statement>> getStatements() {
		return ResponseEntity.ok(service.getStatements());
	}

	@DeleteMapping("/delete/{id}")
	public void deleteById(@PathVariable int id) {
		service.deleteById(id);
	}
	
	@PutMapping("/deduct/{customerId}")
    public ResponseEntity<Boolean> deductAmount(
            @PathVariable Long customerId,
            @RequestParam double amount) {
        try {
            boolean result = service.deductAmount(customerId, amount);
            return ResponseEntity.ok(result);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(false);
        }
    }
}
