package com.demo.SpringExSecurity.model;
import java.util.Collection;
import java.util.Collections;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
public class UserPrincipal implements UserDetails{
	private static final long serialVersionUID = 1L;
	private Student student;
	public UserPrincipal(Student student) {
		super();
		this.student = student; 
	}
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return Collections.singleton(new SimpleGrantedAuthority("USER"));
	}
	@Override
	public String getPassword() {
		return student.getPassword();
	}
	@Override
	public String getUsername() {
		return student.getUsername();
	}
}
