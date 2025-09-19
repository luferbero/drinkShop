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

import com.spring.drinkshop.dto.CustomerRequest;
import com.spring.drinkshop.dto.CustomerResponse;
import com.spring.drinkshop.service.CustomerService;

@RestController
@RequestMapping("/customer")
public class CustomerController {
	
	@Autowired
	private CustomerService customerService;
	
	@GetMapping("/all")
	public ResponseEntity<List<CustomerResponse>> getAllCustomer(){
		List<CustomerResponse> getAllCustomer = customerService.getAllCustomer();
		return ResponseEntity.ok(getAllCustomer);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<CustomerResponse> getOneCustomer(@PathVariable Long id){
		CustomerResponse getOneCustomer = customerService.getOneCustomer(id);
		return ResponseEntity.ok(getOneCustomer);
	}
	
	@PostMapping("/post")
	public ResponseEntity<CustomerResponse> createCustomer(@RequestBody CustomerRequest customerRequest){
		CustomerResponse savedCustomer = customerService.createCustomer(customerRequest);
		return ResponseEntity.ok(savedCustomer);
	}
	
	@PatchMapping("/{id}")
	public ResponseEntity<CustomerResponse> updateCustomer(@PathVariable Long id, @RequestBody CustomerRequest customerRequest){
		CustomerResponse updateCustomer = customerService.updateCustomer(id, customerRequest);
		return ResponseEntity.ok(updateCustomer);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> deleteCustomer(@PathVariable Long id){
		customerService.deleteCustomer(id);
		return ResponseEntity.noContent().build();
	}
}
