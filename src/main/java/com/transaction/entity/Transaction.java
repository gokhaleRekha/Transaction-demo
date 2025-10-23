package com.transaction.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Entity;

@Entity
public class Transaction {
	private Long transactionId;
	private String customerName;
	private BigDecimal amount;
	private LocalDate date;

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public Long getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(Long transactionId) {
		this.transactionId = transactionId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}


	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public Transaction() {
		super();
		// TODO Auto-generated constructor stub
	}
	

	public Transaction(Long transactionId, String customerName, BigDecimal amount, LocalDate date) {
		super();
		this.transactionId = transactionId;
		this.customerName = customerName;
		this.amount = amount;
		this.date = date;
	}

	@Override
	public String toString() {
		return "Transaction [transactionId=" + transactionId + ", customerName=" + customerName + ", amount=" + amount
				+ ", date=" + date + "]";
	}

	

}
