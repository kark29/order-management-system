package com.example.orders.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Service;

import com.example.orders.dto.request.CreateOrderRequest;
import com.example.orders.dto.request.OrderSearchRequest;
import com.example.orders.dto.request.UpdateOrderRequest;
import com.example.orders.dto.response.OrderResponse;
import com.example.orders.entity.Order;
import com.example.orders.entity.OrderStatus;
import com.example.orders.exception.OrderNotFoundException;
import com.example.orders.mapper.OrderMapper;
import com.example.orders.repository.OrderRepository;
import com.example.orders.service.OrderService;
import com.example.orders.specification.OrderSpecification;

@Service
public class OrderServiceImpl implements OrderService {

	private final OrderRepository orderRepository;
	private final OrderMapper orderMapper;

	@Autowired
	public OrderServiceImpl(OrderRepository orderRepository, OrderMapper orderMapper) {
		this.orderRepository = orderRepository;
		this.orderMapper = orderMapper;
	}

	@Override
	public OrderResponse createOrder(CreateOrderRequest request) {

		Order order = orderMapper.toEntity(request);

		if (order.getStatus() == null) {
			order.setStatus(OrderStatus.PENDING);
		}

		Order savedOrder = orderRepository.save(order);

		return orderMapper.toResponse(savedOrder);

	}

	@Override
	public Page<OrderResponse> getAllOrders(
			@PageableDefault(size = 5, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {

		return orderRepository.findAll(pageable).map(orderMapper::toResponse);
	}

	@Override
	public OrderResponse getOrderById(Long id) {

		Order order = orderRepository.findById(id).orElseThrow(() -> new OrderNotFoundException(id));

		return orderMapper.toResponse(order);
	}

	@Override
	public OrderResponse updateOrder(Long id, UpdateOrderRequest request) {

		Order order = orderRepository.findById(id).orElseThrow(() -> new OrderNotFoundException(id));

		orderMapper.updateEntity(request, order);

		Order updatedOrder = orderRepository.save(order);

		return orderMapper.toResponse(updatedOrder);
	}

	@Override
	public void deleteOrder(Long id) {

		Order order = orderRepository.findById(id).orElseThrow(() -> new OrderNotFoundException(id));

		orderRepository.delete(order);
	}

	@Override
	public List<OrderResponse> getOrdersByStatus(OrderStatus status) {

		return orderRepository.findByStatus(status).stream().map(orderMapper::toResponse).toList();
	}

	@Override
	public List<OrderResponse> getOrdersByCustomerEmail(String customerEmail) {

		return orderRepository.findByCustomerEmail(customerEmail).stream().map(orderMapper::toResponse).toList();
	}

	@Override
	public List<OrderResponse> getOrdersByProductName(String productName) {

		return orderRepository.findByProductNameContainingIgnoreCase(productName).stream().map(orderMapper::toResponse)
				.toList();
	}

	@Override
	public Page<OrderResponse> searchOrders(OrderSearchRequest request, Pageable pageable) {

		Specification<Order> specification =
		        (root, query, criteriaBuilder) -> criteriaBuilder.conjunction();
		        
		// Filter by Status
		if (request.getStatus() != null) {
			specification = specification.and(OrderSpecification.hasStatus(request.getStatus()));
		}

		// Filter by Customer Email
		if (request.getCustomerEmail() != null && !request.getCustomerEmail().isBlank()) {

			specification = specification.and(OrderSpecification.hasCustomerEmail(request.getCustomerEmail()));
		}

		// Filter by Product Name
		if (request.getProductName() != null && !request.getProductName().isBlank()) {

			specification = specification.and(OrderSpecification.hasProductName(request.getProductName()));
		}

		return orderRepository.findAll(specification, pageable).map(orderMapper::toResponse);
	}
}
