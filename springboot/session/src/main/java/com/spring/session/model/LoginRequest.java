package com.spring.session.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class LoginRequest {

	@Id
	private int id;
	private String username;
	private String password;
	
	public LoginRequest() {
		super();
	}
	
	public LoginRequest(int id, String username, String password) {
		super();
		this.id = id;
		this.username = username;
		this.password = password;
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
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}

	@Override
	public String toString() {
		return "LoginRequest [username=" + username + ", password=" + password + "]";
	}
	
}
