package com.example.orders.dto.request;

import com.example.orders.entity.OrderStatus;

public class OrderSearchRequest {
	private OrderStatus status;

	private String customerEmail;

	private String productName;

	public OrderStatus getStatus() {
		return status;
	}

	public void setStatus(OrderStatus status) {
		this.status = status;
	}

	public String getCustomerEmail() {
		return customerEmail;
	}

	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}
}
