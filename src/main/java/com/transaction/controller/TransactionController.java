package com.transaction.controller;

<<<<<<< HEAD
=======
import java.util.Map;

>>>>>>> cc55d9aebbf733946957ffff6e74847dce4a5e2d
import org.hibernate.cfg.Environment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.transaction.dto.CustomerRewardWithPeriod;
import com.transaction.exception.ResourceNotFoundException;
import com.transaction.service.TransactionService;

import jakarta.validation.Valid;
<<<<<<< HEAD
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
=======
>>>>>>> cc55d9aebbf733946957ffff6e74847dce4a5e2d
import jakarta.validation.constraints.NotBlank;

@RestController
@RequestMapping("customers")
public class TransactionController {
	private static Logger logger = LoggerFactory.getLogger(TransactionController.class);

	@Autowired
	TransactionService transactionService;

	@Autowired
	Environment environment;

	/**
<<<<<<< HEAD
=======
	 * Handle Get request to calculate rewards for all the transaction
	 * 
	 * @return
	 * @throws ResourceNotFoundException
	 */
	@GetMapping
	public ResponseEntity<Map<String, Map<String, Integer>>> getRewards() throws ResourceNotFoundException {
		logger.info("Inside Controller Received request to fetch reward points for all the transaction");
		Map<String, Map<String, Integer>> rewardPoints = transactionService.getRewards();
		return ResponseEntity.status(HttpStatus.OK).body(rewardPoints);

	}

	/**
>>>>>>> cc55d9aebbf733946957ffff6e74847dce4a5e2d
	 * Handle get request to calculate customers rewards for a given period
	 * 
	 * @param customerName
	 * @param months
	 * @return
	 * @throws ResourceNotFoundException
	 */

<<<<<<< HEAD
	@GetMapping("/rewards")
	public ResponseEntity<CustomerRewardWithPeriod> getCustomerRewards(
			@RequestParam @Valid @NotBlank(message = "Customer name cannot be empty") String customerName,
			@RequestParam @Valid @Min(value = 1, message = "Month cannot be less than 1") @Max(value = 3, message = "Month cannot be greater than 3") Integer months)
			throws ResourceNotFoundException {
=======
	@GetMapping("/rewards/by-months")
	public ResponseEntity<CustomerRewardWithPeriod> getCustomerRewards(
			@RequestParam @Valid @NotBlank(message = "Customer name cannot be empty") String customerName,
			@RequestParam Integer months) throws ResourceNotFoundException {
>>>>>>> cc55d9aebbf733946957ffff6e74847dce4a5e2d
		logger.info("Insode Controller Received request to calculate rewards for particulat customer");
		CustomerRewardWithPeriod response = transactionService.getCustomerRewards(customerName, months);
		return ResponseEntity.status(HttpStatus.OK).body(response);

	}

}
