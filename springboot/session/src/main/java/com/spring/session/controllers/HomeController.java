package com.spring.session.controllers;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
//import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.session.model.LoginRequest;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
@RestController 
public class HomeController {
	
	@Autowired
	AuthenticationManager authenticationManager;
	
	@RequestMapping("/")
	public String homeController(HttpServletRequest http) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		return "okay"+authentication.getName();
	}
	
//	@RequestMapping("/token")
//	public CsrfToken getToken(HttpServletRequest http) {
//		return (CsrfToken)http.getAttribute("_csrf");
//	}
	
	
	@PostMapping("/rest-login")
	@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
	public ResponseEntity<String> restuarentlogin(@RequestBody LoginRequest loginrequest, HttpServletRequest request) {
	    System.out.println("Login controller hit for: " + loginrequest.getUsername());
	Authentication authenticate = authenticationManager.authenticate(
			new UsernamePasswordAuthenticationToken(loginrequest.getUsername(), loginrequest.getPassword()));
	System.out.println("Authorities: " + authenticate.getAuthorities());
	System.out.println(authenticate);
	    SecurityContext securityContext = SecurityContextHolder.getContext();
	    securityContext.setAuthentication(authenticate);
	    
	    request.getSession(true).setAttribute(
	        HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,
	        securityContext);

	    return ResponseEntity.ok("Login successful for " + loginrequest.getUsername());
	}
	
	@PostMapping("/custom-login")
	@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
	public ResponseEntity<String> login(@RequestBody LoginRequest loginrequest, HttpServletRequest request) {
	    System.out.println("Login controller hit for: " + loginrequest.getUsername());
	Authentication authenticate = authenticationManager.authenticate(
			new UsernamePasswordAuthenticationToken(loginrequest.getUsername(), loginrequest.getPassword()));
	System.out.println("Authorities: " + authenticate.getAuthorities());
	System.out.println(authenticate);
	    SecurityContext securityContext = SecurityContextHolder.getContext();
	    securityContext.setAuthentication(authenticate);
	    
	    request.getSession(true).setAttribute(
	        HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,
	        securityContext);

	    return ResponseEntity.ok("Login successful for " + loginrequest.getUsername());
	}
	
	@GetMapping("/logout") 
	public ResponseEntity<String> logout(HttpServletRequest request) {
	    HttpSession session = request.getSession(false);
	    if (session != null) {
	        session.invalidate(); 
	    }
	    SecurityContextHolder.clearContext(); 
	    return ResponseEntity.ok("Logged out successfully");
	}
}