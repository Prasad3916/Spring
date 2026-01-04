package com.internal.concept.beanlifecycle;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Address {

	public Address() {
		System.out.println("address hashcode:"+ this.hashCode());
	}
}
