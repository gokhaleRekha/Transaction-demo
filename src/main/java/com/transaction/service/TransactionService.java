package com.transaction.service;

<<<<<<< HEAD
import java.math.BigDecimal;
=======
>>>>>>> cc55d9aebbf733946957ffff6e74847dce4a5e2d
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
<<<<<<< HEAD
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

=======
	 * service class method to find reward points for all the transaction for each
	 * customer month wise
	 * 
	 * @return
	 * @throws ResourceNotFoundException
	 */
	public Map<String, Map<String, Integer>> getRewards() throws ResourceNotFoundException {
		logger.info("starting getRewards method");
		List<Transaction> listOfTransaction = transactionRepository.findAll();
		if (listOfTransaction.isEmpty()) {
			logger.warn("No transaction found");
			throw new ResourceNotFoundException("RESOURCE_NOT_FOUND");
		}
		Map<String, Map<String, Integer>> result = new HashMap<>();
		for (Transaction t1 : listOfTransaction) {
			String customerName = t1.getCustomerName();
			String month = t1.getDate().getMonth().toString();
			int points = calculatePoints(t1.getAmount());
			result.putIfAbsent(customerName, new HashMap<>());
			Map<String, Integer> monthlyPoints = result.get(customerName);
			monthlyPoints.put(month, monthlyPoints.getOrDefault(month, 0) + points);
		}
		return result;
	}
	
	/**
	 * service class method to calculate reward points when the total amount is
	 * given
	 * 
	 * @param amount
	 * @return
	 */

	public int calculatePoints(double amount) {
		logger.info("Inside calicaulatePoints method which calculates reward points");
		int points = 0;
		if (amount > 100) {
			points += (amount - 100) * 2;
			points += 50;

		} else if (amount <= 100 && amount > 50)
			points += (amount - 50);
>>>>>>> cc55d9aebbf733946957ffff6e74847dce4a5e2d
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
