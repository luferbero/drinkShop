package com.spring.drinkshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.drinkshop.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
