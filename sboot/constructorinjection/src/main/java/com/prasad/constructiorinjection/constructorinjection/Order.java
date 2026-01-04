package com.prasad.constructiorinjection.constructorinjection;

import org.springframework.stereotype.Component;

@Component
public class Order {
	
	
	

//	private int productId;
//	private String productName;
//	private Customer customer;
//	public Order(int productId, String productName, Customer customer) {
//		super();
//		this.productId = productId;
//		this.productName = productName;
//		this.customer = customer;
//	}
//	
//	public Customer getCustomer() {
//		return customer;
//	}
//	@Override
//	public String toString() {
//		return "Order [productId=" + productId + ", productName=" + productName + ", customer=" + customer + "]";
//	}
	String orderMethod() {
		return "Order Method";
	}
	
}
