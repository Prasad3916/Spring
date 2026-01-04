package com.hibernate.orm.mapping.entity.manytoone;


import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Mobiles {

	@Id
	private int id;
	private String name;
	private String description;
	private double price;
	
	@ManyToOne(cascade=CascadeType.ALL)
	private Person person;
	public Mobiles() {
		super();
	}
	public Mobiles(int id, String name, String description, double price, Person person) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
		this.price = price;
		this.person = person;
	}
	public Person getPerson() {
		return person;
	}
	public void setPerson(Person person) {
		this.person = person;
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
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	
	
}
