package com.prasad.constructiorinjection.constructorinjection;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Customer {
	
//	@Autowired
//	private Order order;
//	
//
//	public Order getOrder() {
//		return order;
//	}
//
//
//	public void setOrder(Order order) {
//		this.order = order;
//	}


	//	private String name;
//	private String contact;
//	private String location;
//	public Customer(String name, String contact, String location) {
//		super();
//		this.name = name;
//		this.contact = contact;
//		this.location = location;
//	}
//	@Override
//	public String toString() {
//		return "Customer [name=" + name + ", contact=" + contact + ", location=" + location + "]";
//	}
	String custmerMethod() {
		return "Customer Method...";
	}
	
}
