package com.prasad.constructiorinjection.ConstructorInjectionAnnotationConfiguration;

import org.springframework.stereotype.Component;

@Component
public class Order {

	void order() {
		System.out.println("Order Class Loaded");
	}
}
