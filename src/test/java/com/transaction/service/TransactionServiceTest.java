package com.transaction.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.transaction.dto.CustomerRewardWithPeriod;
import com.transaction.entity.Transaction;
import com.transaction.exception.ResourceNotFoundException;
import com.transaction.repository.TransactionRepository;

@ExtendWith(MockitoExtension.class)
public class TransactionServiceTest {
	@InjectMocks
	private TransactionService transactionService;

	@Mock
	private TransactionRepository transactionRepository;

	/**
	 * Testing CalculatePoints method when points are between 50 to 100
	 */
	@Test
	public void testCalculatePointsBetween50and100() {
		BigDecimal amount = new BigDecimal(75.0);
		int expectedPoints = 25;
		int actualPoints = transactionService.calculatePoints(amount);
		assertEquals(expectedPoints, actualPoints);

	}

	/**
	 * Testing CalculatePoints method when points are above 100
	 */

	@Test
	public void testCalculatePointsAbove100() {
		BigDecimal amount = new BigDecimal(120.0);
		int expectedPoints = 90;
		int actualPoints = transactionService.calculatePoints(amount);
		assertEquals(expectedPoints, actualPoints);

	}

	/**
	 * Testing CalculatePoints method when points are below 50
	 */
	@Test
	public void testCalculatePointsBelow50() {
		BigDecimal amount = new BigDecimal(40.0);
		int expectedPoints = 0;
		int actualPoints = transactionService.calculatePoints(amount);
		assertEquals(expectedPoints, actualPoints);

	}

	/**
	 * Testing getCustomeRewards method when valid inputs are given
	 * 
	 * @throws ResourceNotFoundException
	 */
	@Test
	public void testGetCustomerRewards_validCustomer_returnsRewardDetails() throws ResourceNotFoundException {
		String customerName = "Jeevitha";
		int months = 3;
		LocalDate now = LocalDate.now();

		List<Transaction> transactions = List.of(
				new Transaction(1L, customerName, new BigDecimal(120.0), now.minusDays(10)),
				new Transaction(4L, customerName, new BigDecimal(75.0), now.minusDays(40)),
				new Transaction(5L, customerName, new BigDecimal(45.0), now.minusDays(70)));

		Mockito.when(transactionRepository.findByCustomerNameAndDateBetween(Mockito.eq(customerName),
				Mockito.any(LocalDate.class), Mockito.any(LocalDate.class))).thenReturn(transactions);

		CustomerRewardWithPeriod result = transactionService.getCustomerRewards(customerName, months);

		Assertions.assertEquals(customerName, result.getCustomerName());
		Assertions.assertEquals(3, result.getMonthlyBreadown().size());
		Assertions.assertTrue(result.getTotalPoints() > 0);
		Assertions.assertEquals(transactions.size(), result.getTransaction().size());
	}

	/**
	 * Testing GetCustomerRewards method when exception is thrown
	 */

	@Test
	public void testGetCustomerRewards_noTransactions_throwsException() {
		String customerName = "Jeevitha";
		int months = 2;

		Mockito.when(transactionRepository.findByCustomerNameAndDateBetween(Mockito.eq(customerName),
				Mockito.any(LocalDate.class), Mockito.any(LocalDate.class))).thenReturn(Collections.emptyList());

		Assertions.assertThrows(ResourceNotFoundException.class, () -> {
			transactionService.getCustomerRewards(customerName, months);
		});
	}
}
