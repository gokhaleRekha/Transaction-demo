package com.transaction.dto;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import com.transaction.entity.Transaction;

import jakarta.validation.constraints.NotBlank;

public class CustomerRewardWithPeriod {
	@NotBlank(message = "Customer name cannot be empty")
	private String customerName;
	private LocalDate startDate;
	private LocalDate endDate;
	private int totalPoints;
	private Map<String, Integer> monthlyBreadown;
	private List<Transaction> transaction;

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	public int getTotalPoints() {
		return totalPoints;
	}

	public void setTotalPoints(int totalPoints) {
		this.totalPoints = totalPoints;
	}

	public Map<String, Integer> getMonthlyBreadown() {
		return monthlyBreadown;
	}

	public void setMonthlyBreadown(Map<String, Integer> monthlyBreadown) {
		this.monthlyBreadown = monthlyBreadown;
	}

	public List<Transaction> getTransaction() {
		return transaction;
	}

	public void setTransaction(List<Transaction> transaction) {
		this.transaction = transaction;
	}

	public CustomerRewardWithPeriod(@NotBlank(message = "Customer name cannot be empty") String customerName,
			LocalDate startDate, LocalDate endDate, int totalPoints, Map<String, Integer> monthlyBreadown,
			List<Transaction> transaction) {
		super();
		this.customerName = customerName;
		this.startDate = startDate;
		this.endDate = endDate;
		this.totalPoints = totalPoints;
		this.monthlyBreadown = monthlyBreadown;
		this.transaction = transaction;
	}

	public CustomerRewardWithPeriod() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "CustomerRewardWithPeriod [customerName=" + customerName + ", startDate=" + startDate + ", endDate="
				+ endDate + ", totalPoints=" + totalPoints + ", monthlyBreadown=" + monthlyBreadown + ", transaction="
				+ transaction + "]";
	}

}
