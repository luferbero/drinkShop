package com.spring.drinkshop.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public record OrderResponse(Long id, String product, LocalDate oderDate, Double price, String orderStatus, CustomerResponse customerResponse) {
	
	public OrderResponse(Long id, String product, LocalDate oderDate, Double price, String orderStatus) {
		this(id, product, oderDate, price, orderStatus, null);
	}
}
