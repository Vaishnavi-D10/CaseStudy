package com.eshopping.WalletService.pojo;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
public class Ewallet {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) // Add this
	private int ewalletId;
	private long customerId;
	private double currentBalance;

	@OneToMany(mappedBy = "ewallet", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<Statement> statements;

	public void addStatement(Statement statement) {
		if (statements == null) {
			statements = new ArrayList<>();
		}
		statements.add(statement);
	}

	// Constructors
	public Ewallet() {
	}

	public Ewallet(int ewalletId, double currentBalance, List<Statement> statements) {
		this.ewalletId = ewalletId;
		this.currentBalance = currentBalance;
		this.statements = statements;
	}

	// Getters and Setters
	public int getEwalletId() {
		return ewalletId;
	}

	public void setEwalletId(int ewalletId) {
		this.ewalletId = ewalletId;
	}
	

	public long getCustomerId() {
		return customerId;
	}

	public void setCustomerId(long customerId) {
		this.customerId = customerId;
	}

	public double getCurrentBalance() {
		return currentBalance;
	}

	public void setCurrentBalance(double currentBalance) {
		this.currentBalance = currentBalance;
	}

	public List<Statement> getStatements() {
		return statements;
	}

	public void setStatements(List<Statement> statements) {
		this.statements = statements;
	}

	@Override
	public String toString() {
		return "Ewallet [ewalletId=" + ewalletId + ", currentBalance=" + currentBalance + ", statements=" + statements
				+ "]";
	}

}
