package com.demo.SpringExSecurity.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.demo.SpringExSecurity.model.Student;
import com.demo.SpringExSecurity.repository.StudentRepo;

@Service
public class UserService {
	
	@Autowired 
	StudentRepo repo; 
	
	@Autowired 
	private BCryptPasswordEncoder bCryptPasswordEncoder;
	
	@Autowired
	AuthenticationManager am; 
	  @Autowired
	    private JwtService jwtService;

	public List<Student> getStudents(){
		return repo.findAll();
	}
	
	public Student register(@RequestBody Student student) {
		student.setPassword(bCryptPasswordEncoder.encode(student.getPassword()));
		return repo.save(student);
	}
	
	public String validate(Student student) {
		Authentication manager=am.authenticate(
				new UsernamePasswordAuthenticationToken(
						student.getUsername(), student.getPassword())
				);
		return manager.isAuthenticated()?jwtService.genarateToken(student.getUsername()):"invalid user";
	}
}
 