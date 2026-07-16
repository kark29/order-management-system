package com.example.orders.specification;

import org.springframework.data.jpa.domain.Specification;

import com.example.orders.entity.Order;
import com.example.orders.entity.OrderStatus;

public class OrderSpecification {
	public static Specification<Order> hasStatus(OrderStatus status) {

	    return (root, query, criteriaBuilder) ->
	            criteriaBuilder.equal(root.get("status"), status);

	}
	
	public static Specification<Order> hasCustomerEmail(String email) {

	    return (root, query, criteriaBuilder) ->
	            criteriaBuilder.equal(root.get("customerEmail"), email);

	}
	
	public static Specification<Order> hasProductName(String productName) {

	    return (root, query, criteriaBuilder) ->
	            criteriaBuilder.like(

	                    criteriaBuilder.lower(root.get("productName")),

	                    "%" + productName.toLowerCase() + "%"

	            );

	}
}
