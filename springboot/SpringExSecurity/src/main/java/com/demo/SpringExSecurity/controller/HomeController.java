package com.demo.SpringExSecurity.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
 import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.demo.SpringExSecurity.model.Student;
import com.demo.SpringExSecurity.service.JwtService;
import com.demo.SpringExSecurity.service.UserService;

import jakarta.servlet.http.HttpServletRequest;
@RestController
public class HomeController {
	@Autowired
	private UserService userService;
	
	@Autowired
	JwtService jwtService;
	
	@GetMapping("/") 
	public List<Student> greet(HttpServletRequest request) {
		return  userService.getStudents();
	}
	@GetMapping("/csrf-token")
	public CsrfToken getCsrfToken(HttpServletRequest request) { 
		return (CsrfToken)request.getAttribute("_csrf");
	}
	@PostMapping("/student")
	public Student addStudent(@RequestBody Student student) {
		return  userService.register(student);
	}
	@PostMapping("/login")
	public String login(@RequestBody Student student) {
		System.out.println(student);
		return userService.validate(student);  
	}
}
