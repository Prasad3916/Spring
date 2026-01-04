package com.prasad.constructiorinjection.ConstructorInjectionAnnotationConfiguration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Customer {

	@Autowired
	private Order order;
	
	public Order getOrder() {
		return order;
	}

	public void setOrder(Order order) {
		this.order = order;
	}

	void getCustomer() {
		System.out.println("Customer Class Loaded");
		order.order();
	}
}
