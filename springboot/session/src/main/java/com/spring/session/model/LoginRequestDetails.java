package com.spring.session.model;

import java.util.Collection;
import java.util.List;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class LoginRequestDetails implements UserDetails{

	private static final long serialVersionUID = 1L;
	
	private LoginRequest loginRequest;   
	
	public LoginRequestDetails(LoginRequest loginRequest) {
		super();
		this.loginRequest = loginRequest;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {

		return List.of(new SimpleGrantedAuthority("ROLE_LOGINREQUEST"));
	}

	@Override
	public String getPassword() {

		return loginRequest.getPassword();
	}

	@Override
	public String getUsername() {
		
		return loginRequest.getUsername();
	}

}
