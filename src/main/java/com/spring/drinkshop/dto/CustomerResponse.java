package com.spring.drinkshop.dto;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public record CustomerResponse(Long id, String name, String email, String telephone, LocalDate registrationDate, List<OrderResponse> orders) {
	
	public CustomerResponse(Long id, String name) {
		this(id, name, null, null, null, null);
	}
}
