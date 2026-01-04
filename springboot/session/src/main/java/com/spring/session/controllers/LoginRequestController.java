package com.spring.session.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.spring.session.model.LoginRequest;
import com.spring.session.service.LoginRequestService;

@RestController
public class LoginRequestController {
	
	@Autowired 
	private LoginRequestService service;
	
	@PostMapping("/adduser")
	public String addUser(@RequestBody LoginRequest user) {
		return service.addUser(user);
	}
	
	@GetMapping("/user/{id}")
	public LoginRequest getUserById(@PathVariable int id) {
		return service.getUserById(id);
	}
	 
	@GetMapping("/users")
	public List<LoginRequest> getAllUsers(){
		return service.getAllUsers();
	}
}
