package com.example.orders.service;

import java.util.List;

import com.example.orders.dto.request.CreateOrderRequest;
import com.example.orders.dto.request.UpdateOrderRequest;
import com.example.orders.dto.response.OrderResponse;

public interface OrderService {

	OrderResponse createOrder(CreateOrderRequest request);

	List<OrderResponse> getAllOrders();

	OrderResponse getOrderById(Long id);

	OrderResponse updateOrder(Long id, UpdateOrderRequest request);

	void deleteOrder(Long id);
}
