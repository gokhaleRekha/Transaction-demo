package com.transaction.entity;

<<<<<<< HEAD
import java.math.BigDecimal;
=======
>>>>>>> cc55d9aebbf733946957ffff6e74847dce4a5e2d
import java.time.LocalDate;

import jakarta.persistence.Entity;

@Entity
public class Transaction {
	private Long transactionId;
	private String customerName;
<<<<<<< HEAD
	private BigDecimal amount;
	private LocalDate date;

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

=======
	private Double amount;
	private LocalDate date;

>>>>>>> cc55d9aebbf733946957ffff6e74847dce4a5e2d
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

<<<<<<< HEAD
=======
	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}
>>>>>>> cc55d9aebbf733946957ffff6e74847dce4a5e2d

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
<<<<<<< HEAD
	

	public Transaction(Long transactionId, String customerName, BigDecimal amount, LocalDate date) {
=======

	public Transaction(Long transactionId, String customerName, Double amount, LocalDate date) {
>>>>>>> cc55d9aebbf733946957ffff6e74847dce4a5e2d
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

<<<<<<< HEAD
	

=======
>>>>>>> cc55d9aebbf733946957ffff6e74847dce4a5e2d
}
