package com.spring.drinkshop.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.drinkshop.dto.OrderRequest;
import com.spring.drinkshop.dto.OrderResponse;
import com.spring.drinkshop.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {
	@Autowired
	private OrderService orderService;
	
	@GetMapping("/all")
	public ResponseEntity<List<OrderResponse>> getAllOrders(){
		List<OrderResponse> getAllOrders = orderService.getAllOrders();
		return ResponseEntity.ok(getAllOrders);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<OrderResponse> getOneOrder(@PathVariable Long id){
		OrderResponse getOneOrder = orderService.getOneOrder(id);
		return ResponseEntity.ok(getOneOrder);
	}
	
	@PostMapping("/post")
	public ResponseEntity<OrderResponse> createOrder(@RequestBody OrderRequest orderRequest){
		OrderResponse savedOrder = orderService.createOrder(orderRequest);
		return ResponseEntity.ok(savedOrder);
	}
	
	@PatchMapping("/{id}")
	public ResponseEntity<OrderResponse> updateOrder(@PathVariable Long id, @RequestBody OrderRequest orderRequest){
		OrderResponse updateOrder = orderService.updateOrder(id, orderRequest);
		return ResponseEntity.ok(updateOrder);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> deleteOrder(@PathVariable Long id){
		orderService.deleteOrder(id);
		return ResponseEntity.noContent().build();
	}
}
