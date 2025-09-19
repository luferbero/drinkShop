package com.spring.drinkshop.config;

import java.time.LocalDate;

public record ErrorResponse(int status, String message, String date) {

}
