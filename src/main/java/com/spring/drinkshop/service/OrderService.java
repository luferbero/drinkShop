package com.spring.drinkshop.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.drinkshop.config.ResourceNotFoundException;
import com.spring.drinkshop.dto.CustomerResponse;
import com.spring.drinkshop.dto.OrderRequest;
import com.spring.drinkshop.dto.OrderResponse;
import com.spring.drinkshop.entity.Customer;
import com.spring.drinkshop.entity.Order;
import com.spring.drinkshop.repository.CustomerRepository;
import com.spring.drinkshop.repository.OrderRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class OrderService {
	
	@Autowired
	private OrderRepository repository;
	
	@Autowired
	private CustomerRepository customerRepository;
	
	private OrderResponse toResponse(Order order) {
		Customer customer = order.getCustomer();
		
		CustomerResponse customerResponse = new CustomerResponse(
		        customer.getId(),
		        customer.getName());
		
		OrderResponse orderResponse = new OrderResponse(
				order.getId(),
				order.getProduct(),
				order.getOrderDate(),
				order.getPrice(),
				order.getOrderStatus(),
				customerResponse);
		
		return orderResponse;
	}

	public List<OrderResponse> getAllOrders() {
		List<Order> orderList = repository.findAll();
		
		if (orderList.isEmpty()) {
		    throw new ResourceNotFoundException("Nenhum pedido encontrado!");
		}
		
		return orderList.stream()
				.map(this::toResponse)
				.collect(Collectors.toList());
	}

	public OrderResponse getOneOrder(Long id) {
		Order order = repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Pedido não encontrado!"));
		return toResponse(order);
	}

	public OrderResponse createOrder(OrderRequest orderRequest) {
		Order orderEntity = new Order();
		orderEntity.setProduct(orderRequest.product());
		orderEntity.setOrderDate(LocalDate.now());
		orderEntity.setPrice(orderRequest.price());
		orderEntity.setOrderStatus(orderRequest.orderStatus());
		
		Customer customer = customerRepository.findById(orderRequest.idCustomer())
		        .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado com ID: " + orderRequest.idCustomer()));

		orderEntity.setCustomer(customer);
		
		this.repository.save(orderEntity);
		
		
		return toResponse(orderEntity);
	}

	public OrderResponse updateOrder(Long id, OrderRequest orderRequest) {
		Order order = repository.findById(id)
	            .orElseThrow(() -> new ResourceNotFoundException("Pedido não encontrado para ser atualizado!"));

	        if (orderRequest.product() != null) {
	        	order.setProduct(orderRequest.product());
	        }

	        if (orderRequest.price() != null) {
	        	order.setPrice(orderRequest.price());
	        }
	        
	        if (orderRequest.orderStatus() != null) {
	        	order.setOrderStatus(orderRequest.orderStatus());
	        }

	        Order updated = repository.save(order);
			
			return toResponse(updated);
	}

	public void deleteOrder(Long id) {
		if (!repository.existsById(id)) {
	        throw new ResourceNotFoundException("Pedido com id " + id + " não encontrado para ser deletado!");
	    } else {
	    	repository.deleteById(id);
	    }

	}

}
