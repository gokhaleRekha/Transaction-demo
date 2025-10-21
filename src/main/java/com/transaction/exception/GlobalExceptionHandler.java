package com.transaction.exception;

import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@Autowired
	Environment environment;
	private static Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);
	
	/**
	 * General Exception handler
	 * @param e
	 * @return
	 */
	@ExceptionHandler
	public ResponseEntity<ErrorMessage> generalException(Exception e) {
		logger.error("General Exception occurred");
		ErrorMessage error = new ErrorMessage();
		error.setErrorCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
		error.setErrorMessage(environment.getProperty("GENERAL_EXCEPTION"));
		return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
	}
	/**
	 * ResourceNotFound Exception handler
	 * @param e
	 * @return
	 */

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorMessage> ResourceNotFoundExceptionHandler(ResourceNotFoundException e) {
		logger.error("ResourceNotFoundException Exception occurred");
		ErrorMessage error = new ErrorMessage();
		error.setErrorCode(HttpStatus.BAD_REQUEST.value());
		error.setErrorMessage(environment.getProperty("GENERAL_EXCEPTION"));
		return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
	}
	/**
	 * MethodArgumentNotValid Exception handler
	 * @param e
	 * @return
	 */

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorMessage> MethodArgumentNotValidExceptionHandler(MethodArgumentNotValidException e) {
		logger.error("MethodArgumentNotValidException  occurred");
		ErrorMessage error = new ErrorMessage();
		error.setErrorCode(HttpStatus.BAD_REQUEST.value());
		error.setErrorMessage(e.getBindingResult().getAllErrors().stream().map(ObjectError::getDefaultMessage)
				.collect(Collectors.joining(",")));
		return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
	}
	
	/**
	 * ConstraintViolation exception Handler
	 * @param e
	 * @return
	 */

	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<ErrorMessage> ConstraintViolationExceptionHandler(ConstraintViolationException e) {
		logger.error("MethodArgumentNotValidException  occurred");
		ErrorMessage error = new ErrorMessage();
		error.setErrorCode(HttpStatus.BAD_REQUEST.value());
		error.setErrorMessage(e.getConstraintViolations().stream().map(ConstraintViolation::getMessage)
				.collect(Collectors.joining(",")));
		return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
	}
}
