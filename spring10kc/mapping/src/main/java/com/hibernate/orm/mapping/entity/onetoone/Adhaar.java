package com.hibernate.orm.mapping.entity.onetoone;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Adhaar {
	@Id
	private int id;
	private String adhaar;
	
	public Adhaar() {
		super();
	}
	
	public Adhaar(int id, String adhaar) {
		super();
		this.id = id;
		this.adhaar = adhaar;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public int getId() {
		return id;
	}
	
	public String getAdhaar() { 
		return adhaar;
	}
	
	public void setAdhaar(String adhaar) {
		this.adhaar = adhaar;
	}
	 
}