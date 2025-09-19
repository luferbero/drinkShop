package com.spring.drinkshop.dto;

public record OrderRequest(String product, Double price, String orderStatus, Long idCustomer) {
}