package com.example.orders.mapper;

import org.springframework.stereotype.Component;

import com.example.orders.dto.request.CreateOrderRequest;
import com.example.orders.dto.request.UpdateOrderRequest;
import com.example.orders.dto.response.OrderResponse;
import com.example.orders.entity.Order;

@Component
public class OrderMapper {
	public Order toEntity(CreateOrderRequest request) {

		Order order = new Order();

		order.setCustomerName(request.getCustomerName());
		order.setCustomerEmail(request.getCustomerEmail());
		order.setProductName(request.getProductName());
		order.setQuantity(request.getQuantity());
		order.setPrice(request.getPrice());
		order.setStatus(request.getStatus());

		return order;
	}

	public OrderResponse toResponse(Order order) {

		OrderResponse response = new OrderResponse();

		response.setId(order.getId());
		response.setCustomerName(order.getCustomerName());
		response.setCustomerEmail(order.getCustomerEmail());
		response.setProductName(order.getProductName());
		response.setQuantity(order.getQuantity());
		response.setPrice(order.getPrice());
		response.setStatus(order.getStatus());
		response.setCreatedAt(order.getCreatedAt());

		return response;
	}
	
	public void updateEntity(UpdateOrderRequest request, Order order) {

	    order.setCustomerName(request.getCustomerName());
	    order.setCustomerEmail(request.getCustomerEmail());
	    order.setProductName(request.getProductName());
	    order.setQuantity(request.getQuantity());
	    order.setPrice(request.getPrice());
	    order.setStatus(request.getStatus());
	}
}
