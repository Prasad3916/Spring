package com.hibernate.orm.mapping.entity.onetoone;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Employee {
	
	@Id
	private int id;
	private String name;
	private String role;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="adhaar_id")
	private Adhaar adhaar;

	public Employee() {
		super();
	}

	public Employee(int id, String name, String role, Adhaar adhaar) {
		super();
		this.id = id;
		this.name = name;
		this.role = role;
		this.adhaar = adhaar;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public Adhaar getAdhaar() {
		return adhaar;
	}

	public void setAdhaar(Adhaar adhaar) {
		this.adhaar = adhaar;
	}
	
}
