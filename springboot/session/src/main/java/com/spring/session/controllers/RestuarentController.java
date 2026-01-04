package com.spring.session.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.spring.session.model.Restuarent;
import com.spring.session.service.RestuarentService;

@RestController
public class RestuarentController {

	@Autowired
	private RestuarentService service; 
	
	@PreAuthorize("hasRole('RESTUARENT')")
	@PostMapping("/restaurent/adduser")
	public String addUser(@RequestBody Restuarent user) {
		return service.addUser(user);
	}
	
	@PreAuthorize("hasRole('RESTUARENT')")
	@GetMapping("/restaurent/adduser/{id}")
	public Restuarent getUserById(@PathVariable int id) {
		return service.getUserById(id);
	}
	
	@PreAuthorize("hasRole('RESTUARENT')")
	@GetMapping("/restaurent/users")
	public List<Restuarent> getAllUsers(){
		return service.getAllUsers();
	}
	
}
