package com.example.orders.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.orders.dto.request.CreateOrderRequest;
import com.example.orders.dto.request.OrderSearchRequest;
import com.example.orders.dto.request.UpdateOrderRequest;
import com.example.orders.dto.response.OrderResponse;
import com.example.orders.entity.OrderStatus;

public interface OrderService {

	OrderResponse createOrder(CreateOrderRequest request);

	Page<OrderResponse> getAllOrders(Pageable pageable);

	OrderResponse getOrderById(Long id);

	OrderResponse updateOrder(Long id, UpdateOrderRequest request);

	void deleteOrder(Long id);
	
	List<OrderResponse> getOrdersByStatus(OrderStatus status);
	
	List<OrderResponse> getOrdersByCustomerEmail(String customerEmail);

	List<OrderResponse> getOrdersByProductName(String productName);
	
	Page<OrderResponse> searchOrders(
	        OrderSearchRequest request,
	        Pageable pageable);

}
