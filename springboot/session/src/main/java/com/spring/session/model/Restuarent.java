package com.spring.session.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Restuarent {

	@Id
	private int id;
	private String username;
	private String password;
	public Restuarent(int id, String username, String password) {
		super();
		this.id = id;
		this.username = username;
		this.password = password;
	}
	
	public Restuarent() {
		super();
	}

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	@Override
	public String toString() {
		return "Restuarent [id=" + id + ", username=" + username + ", password=" + password + "]";
	}
	
	
	
}
