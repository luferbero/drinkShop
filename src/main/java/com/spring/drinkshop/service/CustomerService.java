package com.spring.drinkshop.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.drinkshop.config.ResourceNotFoundException;
import com.spring.drinkshop.dto.CustomerRequest;
import com.spring.drinkshop.dto.CustomerResponse;
import com.spring.drinkshop.dto.OrderResponse;
import com.spring.drinkshop.entity.Customer;
import com.spring.drinkshop.repository.CustomerRepository;

@Service
public class CustomerService {

	@Autowired
	private CustomerRepository repository;
	
	private CustomerResponse toResponse(Customer customer) {
		List<OrderResponse> orderResponse = customer.getOrders().stream()
				.map(order -> new OrderResponse(
					order.getId(),
					order.getProduct(),
					order.getOrderDate(),
					order.getPrice(),
					order.getOrderStatus(),
					null
				))
				.collect(Collectors.toList());
		
		CustomerResponse customerResponse = new CustomerResponse(
				customer.getId(),
				customer.getName(),
				customer.getEmail(),
				customer.getTelephone(),
				customer.getRegistrationDate(),
				orderResponse);
		
		return customerResponse;
	}
	
	public CustomerResponse createCustomer(CustomerRequest customerRequest) {
		Customer customerEntity = new Customer();
		customerEntity.setName(customerRequest.name());
		customerEntity.setEmail(customerRequest.email());
		customerEntity.setTelephone(customerRequest.telephone());
		customerEntity.setRegistrationDate(LocalDate.now());
		
		this.repository.save(customerEntity);
		
		return toResponse(customerEntity);
	}

	public List<CustomerResponse> getAllCustomer() {
		List<Customer> customerList = repository.findAll();
		
		if (customerList.isEmpty()) {
		    throw new ResourceNotFoundException("Nenhum cliente encontrado!");
		}
		
		return customerList.stream()
				.map(this::toResponse)
				.collect(Collectors.toList());
	}
	
	public CustomerResponse getOneCustomer(Long id) {
		Customer customer = repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado!"));
		return toResponse(customer);
	}
	
	public CustomerResponse updateCustomer(Long id, CustomerRequest customerRequest) {
        Customer customer = repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado para realizar a atualização!"));

        if (customerRequest.name() != null) {
            customer.setName(customerRequest.name());
        }

        if (customerRequest.email() != null) {
            customer.setEmail(customerRequest.email());
        }

        if (customerRequest.telephone() != null) {
            customer.setTelephone(customerRequest.telephone());
        }

        Customer updated = repository.save(customer);
		
		return toResponse(updated);
	}

	public void deleteCustomer(Long id) {
		if (!repository.existsById(id)) {
	        throw new ResourceNotFoundException("Cliente com id " + id + " não encontrado para ser deletado!");
	    } else {
	    	repository.deleteById(id);
	    }
	}

}
