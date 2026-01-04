package com.internal.concept.beanlifecycle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class Student {

	@Autowired
	private Address address; 
	
	public Student() {
		System.out.println("studen object created : "+this.hashCode());
	}
	@PostConstruct
	public void beanInjected() {
		System.out.println("address object created : "+address.hashCode());
	}
	
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	@Override
	public String toString() {
		return "Student [address=" + address + "]";
	}
	
	@PreDestroy
	public void beanDestroyed() {
		System.out.println("bean destroyed");
	}
	
	
}
