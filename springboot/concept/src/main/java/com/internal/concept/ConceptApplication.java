package com.internal.concept;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//import com.internal.concept.beanlifecycle.Student;

@SpringBootApplication
public class ConceptApplication {

	public static void main(String[] args) {
		SpringApplication.run(ConceptApplication.class, args);
		
	}

}
/*
 * employee object created 156199931 
 * address hashcode:1801021153 
 * studen object created : 908722588 
 * address hashcode:1548271808 
 * address object created :1548271808 
 * address hashcode : 1801021153 
 * student hashcode : 908722588 
 * bean destroyed
 */