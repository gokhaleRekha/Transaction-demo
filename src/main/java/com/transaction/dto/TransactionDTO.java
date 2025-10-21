package com.transaction.dto;

import java.time.LocalDate;

public class TransactionDTO {
	private Long trasactionId;
	private String customerName;
	private Double amount;
	private LocalDate date;

	public Long getTrasactionId() {
		return trasactionId;
	}

	public void setTrasactionId(Long trasactionId) {
		this.trasactionId = trasactionId;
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

	public TransactionDTO(Long trasactionId, String customerName, Double amount, LocalDate date) {
		super();
		this.trasactionId = trasactionId;
		this.customerName = customerName;
		this.amount = amount;
		this.date = date;
	}

	public TransactionDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "TransactionDTO [trasactionId=" + trasactionId + ", customerName=" + customerName + ", amount=" + amount
				+ ", date=" + date + "]";
	}

}
