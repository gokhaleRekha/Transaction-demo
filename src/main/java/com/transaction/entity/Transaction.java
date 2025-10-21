package com.transaction.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;

@Entity
public class Transaction {
	private Long transactionId;
	private String customerName;
	private Double amount;
	private LocalDate date;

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

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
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

	public Transaction(Long transactionId, String customerName, Double amount, LocalDate date) {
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
