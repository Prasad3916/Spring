package com.example.demo.model;

import org.springframework.stereotype.Component;

@Component
public class Home {
	
	private int id;
	private String name;
	private String address;
	
	
	
	public Home() {
		
	}
	public Home(int id, String name, String address) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getAddress() {
		return address;
	}

	

}
