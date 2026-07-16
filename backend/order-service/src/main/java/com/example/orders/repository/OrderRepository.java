package com.example.orders.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.example.orders.entity.Order;
import com.example.orders.entity.OrderStatus;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long>,
JpaSpecificationExecutor<Order> {

	List<Order> findByStatus(OrderStatus status);

	List<Order> findByCustomerEmail(String customerEmail);
	
	List<Order> findByProductNameContainingIgnoreCase(String productName);

}
