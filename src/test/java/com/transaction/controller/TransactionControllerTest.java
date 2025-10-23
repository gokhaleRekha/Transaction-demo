package com.transaction.controller;

<<<<<<< HEAD
import java.math.BigDecimal;
=======
>>>>>>> cc55d9aebbf733946957ffff6e74847dce4a5e2d
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import com.transaction.dto.CustomerRewardWithPeriod;
import com.transaction.entity.Transaction;
import com.transaction.exception.ResourceNotFoundException;
import com.transaction.service.TransactionService;

@ExtendWith(MockitoExtension.class)
public class TransactionControllerTest {
	@Mock
	private TransactionService transactionService;

	@InjectMocks
	private TransactionController transactionController;

	/**
<<<<<<< HEAD
=======
	 * Testing getRewards method for valid input values
	 * 
	 * @throws Exception
	 */
	@Test
	public void testGetRewards() throws Exception {
		Map<String, Map<String, Integer>> mockRewards = new HashMap<>();
		Map<String, Integer> monthlyPoints = new HashMap<>();
		monthlyPoints.put("JULY", 90);
		monthlyPoints.put("OCTOBER", 6);
		mockRewards.put("Raksha", monthlyPoints);
		when(transactionService.getRewards()).thenReturn(mockRewards);
		ResponseEntity<?> response = transactionController.getRewards();
		assertEquals(HttpStatus.OK, response.getStatusCode());
		assertEquals(mockRewards, response.getBody());

	}

	/**
>>>>>>> cc55d9aebbf733946957ffff6e74847dce4a5e2d
	 * Testing getCustomerReward method for valid inputs
	 * 
	 * @throws ResourceNotFoundException
	 */

	@Test
	public void testGetCustomerRewards_validRequest_returnsOkResponse() throws ResourceNotFoundException {
		String customerName = "Raksha";
		int months = 2;
		LocalDate startDate = LocalDate.now().minusMonths(months);
		LocalDate endDate = LocalDate.now();

		Map<String, Integer> monthlyRewards = Map.of("OCTOBER", 120);
<<<<<<< HEAD
		List<Transaction> transactions = List.of(new Transaction(1L, customerName,  new BigDecimal(120.0), endDate.minusDays(10)),
				new Transaction(4L, customerName, new BigDecimal(75.0), endDate.minusDays(40)),
				new Transaction(5L, customerName, new BigDecimal(45.0), endDate.minusDays(70)));
=======
		List<Transaction> transactions = List.of(new Transaction(1L, customerName, 120.0, endDate.minusDays(10)),
				new Transaction(4L, customerName, 75.0, endDate.minusDays(40)),
				new Transaction(5L, customerName, 45.0, endDate.minusDays(70)));
>>>>>>> cc55d9aebbf733946957ffff6e74847dce4a5e2d

		CustomerRewardWithPeriod mockResponse = new CustomerRewardWithPeriod(customerName, startDate, endDate, 120,
				monthlyRewards, transactions);

		Mockito.when(transactionService.getCustomerRewards(customerName, months)).thenReturn(mockResponse);

		ResponseEntity<CustomerRewardWithPeriod> response = transactionController.getCustomerRewards(customerName,
				months);

		Assertions.assertEquals(HttpStatus.OK, response.getStatusCode());
		Assertions.assertEquals(mockResponse, response.getBody());
		Mockito.verify(transactionService).getCustomerRewards(customerName, months);
	}

}
