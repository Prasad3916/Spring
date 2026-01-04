package com.spring.session.model;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class RestauarentDetails implements UserDetails{

	private static final long serialVersionUID = 1L;
	
	public Restuarent restaurent;
	
	public RestauarentDetails(Restuarent restuarent) {
		this.restaurent=restuarent;
	}
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return List.of(new SimpleGrantedAuthority("ROLE_RESTUARENT"));
	}

	@Override
	public String getPassword() {
		return restaurent.getPassword();
	}

	@Override
	public String getUsername() {
		return restaurent.getUsername();
	}

}
