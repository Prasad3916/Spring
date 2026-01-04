package com.spring.session.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.session.model.LoginRequest;
import com.spring.session.repo.LoginRequestRepo;

@Service
public class LoginRequestService {
	
	@Autowired
	private LoginRequestRepo loginRequestRepo;
	
	public String addUser(LoginRequest user) {
		loginRequestRepo.save(user);
		return "user added";
	}
	
	public LoginRequest getUserById(int id) {
		LoginRequest user = loginRequestRepo.findById(id).orElse(null);
		return user;
	}
	 
	public List<LoginRequest> getAllUsers(){
		return loginRequestRepo.findAll();
	}
}