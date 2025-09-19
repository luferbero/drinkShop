package com.spring.drinkshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.drinkshop.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long>{
}
