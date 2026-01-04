package com.internal.concept.beanlifecycle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.annotation.PreDestroy;

@Component
public class Employee {

	@Autowired
	Address address;
	@Autowired
	Student student;
	public Employee() {
		System.out.println("employee object created "+this.hashCode());
	}
	
	@PreDestroy
	public void getHashCode() {
		System.out.println("address hashcode : "+address.hashCode());
		System.out.println("student hashcode : "+student.hashCode());
	}
	
}
