package com.example.orders.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.orders.dto.request.CreateOrderRequest;
import com.example.orders.dto.request.OrderSearchRequest;
import com.example.orders.dto.request.UpdateOrderRequest;
import com.example.orders.dto.response.OrderResponse;
import com.example.orders.entity.OrderStatus;
import com.example.orders.service.OrderService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:5173")
@Tag(name = "Order Management", description = "Operations related to order management")

public class OrderController {
	private final OrderService orderService;

	public OrderController(OrderService orderService) {
		this.orderService = orderService;
	}

	@Operation(summary = "Create a new order")
	@PostMapping
	public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody CreateOrderRequest request) {

		OrderResponse response = orderService.createOrder(request);

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@Operation(summary = "Get all orders")
	@GetMapping
	public Page<OrderResponse> getAllOrders(Pageable pageable) {
		return orderService.getAllOrders(pageable);
	}

	@Operation(summary = "Get all orders of specific Id")
	@GetMapping("/{id}")
	public OrderResponse getOrderById(@PathVariable Long id) {
		return orderService.getOrderById(id);
	}

	@Operation(summary = "Update all orders of specific Id")
	@PutMapping("/{id}")
	public OrderResponse updateOrder(@PathVariable Long id, @Valid @RequestBody UpdateOrderRequest request) {

		return orderService.updateOrder(id, request);
	}

	@Operation(summary = "Delete all orders of specific Id")
	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deleteOrder(@PathVariable Long id) {
		orderService.deleteOrder(id);
	}

	@Operation(summary = "Get all orders of specific status")
	@GetMapping("/filter")
	public List<OrderResponse> getOrdersByStatus(@RequestParam OrderStatus status) {

		return orderService.getOrdersByStatus(status);
	}
	
	@GetMapping("/customer")
	public List<OrderResponse> getOrdersByCustomerEmail(
	        @RequestParam String customerEmail) {

	    return orderService.getOrdersByCustomerEmail(customerEmail);
	}
	
	@GetMapping("/product")
	public List<OrderResponse> getOrdersByProductName(
	        @RequestParam String productName) {

	    return orderService.getOrdersByProductName(productName);
	}
	
	@GetMapping("/search")
	public Page<OrderResponse> searchOrders(

	        @RequestParam(required = false) OrderStatus status,

	        @RequestParam(required = false) String customerEmail,

	        @RequestParam(required = false) String productName,

	        @PageableDefault(size = 5) Pageable pageable) {

	    OrderSearchRequest request = new OrderSearchRequest();

	    request.setStatus(status);
	    request.setCustomerEmail(customerEmail);
	    request.setProductName(productName);

	    return orderService.searchOrders(request, pageable);
	}
}
