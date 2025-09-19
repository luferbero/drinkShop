package com.spring.drinkshop.config;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex){
		String dataFormatada = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/mm/yyyy HH:mm:ss"));
		
		ErrorResponse error = new ErrorResponse(
				HttpStatus.NOT_FOUND.value(),
				ex.getMessage(),
				dataFormatada
		);
		return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
	}
}
