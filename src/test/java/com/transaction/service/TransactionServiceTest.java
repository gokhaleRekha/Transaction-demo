package com.transaction.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

<<<<<<< HEAD
import java.math.BigDecimal;
=======
>>>>>>> cc55d9aebbf733946957ffff6e74847dce4a5e2d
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
<<<<<<< HEAD
		BigDecimal amount = new BigDecimal(75.0);
=======
		double amount = 75.0;
>>>>>>> cc55d9aebbf733946957ffff6e74847dce4a5e2d
		int expectedPoints = 25;
		int actualPoints = transactionService.calculatePoints(amount);
		assertEquals(expectedPoints, actualPoints);

	}

	/**
	 * Testing CalculatePoints method when points are above 100
	 */

	@Test
	public void testCalculatePointsAbove100() {
<<<<<<< HEAD
		BigDecimal amount = new BigDecimal(120.0);
=======
		double amount = 120.0;
>>>>>>> cc55d9aebbf733946957ffff6e74847dce4a5e2d
		int expectedPoints = 90;
		int actualPoints = transactionService.calculatePoints(amount);
		assertEquals(expectedPoints, actualPoints);

	}

	/**
	 * Testing CalculatePoints method when points are below 50
	 */
	@Test
	public void testCalculatePointsBelow50() {
<<<<<<< HEAD
		BigDecimal amount = new BigDecimal(40.0);
=======
		double amount = 40.0;
>>>>>>> cc55d9aebbf733946957ffff6e74847dce4a5e2d
		int expectedPoints = 0;
		int actualPoints = transactionService.calculatePoints(amount);
		assertEquals(expectedPoints, actualPoints);

	}

	/**
<<<<<<< HEAD
=======
	 * Testing GetRewards method with valid Transaction details are given
	 * 
	 * @throws ResourceNotFoundException
	 */
	@Test
	public void testGetRewardsWithTransaction() throws ResourceNotFoundException {
		List<Transaction> transactions = List.of(new Transaction(1L, "Rekha", 120.0, LocalDate.of(2025, 07, 15)),
				new Transaction(4L, "Rekha", 56.0, LocalDate.of(2025, 10, 22)));

		when(transactionRepository.findAll()).thenReturn(transactions);
		Map<String, Map<String, Integer>> rewardPoints = transactionService.getRewards();
		assertEquals(2, rewardPoints.get("Rekha").size());
		assertEquals(90, rewardPoints.get("Rekha").get("JULY"));
		assertEquals(6, rewardPoints.get("Rekha").get("OCTOBER"));
	}

	/**
	 * Testing getRewards when Exception is thrown
	 */

	@Test
	public void testGetRewardsThrowsExceptionWhenEmpty() {
		when(transactionRepository.findAll()).thenReturn(Collections.emptyList());
		assertThrows(ResourceNotFoundException.class, () -> transactionService.getRewards());
	}

	/**
>>>>>>> cc55d9aebbf733946957ffff6e74847dce4a5e2d
	 * Testing getCustomeRewards method when valid inputs are given
	 * 
	 * @throws ResourceNotFoundException
	 */
	@Test
	public void testGetCustomerRewards_validCustomer_returnsRewardDetails() throws ResourceNotFoundException {
		String customerName = "Jeevitha";
		int months = 3;
		LocalDate now = LocalDate.now();

<<<<<<< HEAD
		List<Transaction> transactions = List.of(
				new Transaction(1L, customerName, new BigDecimal(120.0), now.minusDays(10)),
				new Transaction(4L, customerName, new BigDecimal(75.0), now.minusDays(40)),
				new Transaction(5L, customerName, new BigDecimal(45.0), now.minusDays(70)));
=======
		List<Transaction> transactions = List.of(new Transaction(1L, customerName, 120.0, now.minusDays(10)),
				new Transaction(4L, customerName, 75.0, now.minusDays(40)),
				new Transaction(5L, customerName, 45.0, now.minusDays(70)));
>>>>>>> cc55d9aebbf733946957ffff6e74847dce4a5e2d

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
