package com.transaction.service;


import java.math.BigDecimal;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.transaction.dto.CustomerRewardWithPeriod;
import com.transaction.entity.Transaction;
import com.transaction.exception.ResourceNotFoundException;
import com.transaction.repository.TransactionRepository;

@Service
public class TransactionService {
	@Autowired
	TransactionRepository transactionRepository;
	private static Logger logger = LoggerFactory.getLogger(TransactionService.class);

	/**

	 * service class method to calculate reward points when the total amount is
	 * given
	 * 
	 * @param bigDecimal
	 * @return
	 */

	public int calculatePoints(BigDecimal bigDecimal) {
		logger.info("Inside calculatePoints method which calculates reward points");
		int points = 0;

		if (bigDecimal.compareTo(BigDecimal.valueOf(100)) > 0) {
			BigDecimal over100 = bigDecimal.subtract(BigDecimal.valueOf(100));
			points += over100.multiply(BigDecimal.valueOf(2)).intValue();
			points += 50;
		} else if (bigDecimal.compareTo(BigDecimal.valueOf(100)) <= 0
				&& bigDecimal.compareTo(BigDecimal.valueOf(50)) > 0) {
			BigDecimal over50 = bigDecimal.subtract(BigDecimal.valueOf(50));
			points += over50.intValue();
		}
		return points;
	}

	
	/**
	 * Service class method to get the reward point for specific customer for a
	 * specified amount of time
	 * 
	 * @param customerName
	 * @param months
	 * @return
	 * @throws ResourceNotFoundException
	 */

	public CustomerRewardWithPeriod getCustomerRewards(String customerName, Integer months)
			throws ResourceNotFoundException {
		logger.info("Inside getCustomerRewards method which calculates reward points for given customer");
		LocalDate endDate = LocalDate.now();
		LocalDate startDate = endDate.minusMonths(months);
		List<Transaction> transactions = transactionRepository.findByCustomerNameAndDateBetween(customerName, startDate,
				endDate);
		if (transactions.isEmpty()) {
			logger.warn("No transaction found for the given customer");
			throw new ResourceNotFoundException("RESOURCE_NOT_FOUND");
		}
		Map<String, Integer> monthlyRewards = new HashMap<>();
		int totalPoints = 0;
		for (Transaction t2 : transactions) {
			String month = t2.getDate().getMonth().toString();
			int points = calculatePoints(t2.getAmount());
			monthlyRewards.put(month, monthlyRewards.getOrDefault(month, 0) + points);
			totalPoints += points;
		}

		return new CustomerRewardWithPeriod(customerName, startDate, endDate, totalPoints, monthlyRewards,
				transactions);
	}

}
