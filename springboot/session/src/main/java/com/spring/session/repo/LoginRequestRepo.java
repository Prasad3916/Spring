package com.spring.session.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.session.model.LoginRequest;

@Repository
public interface LoginRequestRepo extends JpaRepository<LoginRequest, Integer>{
	
	public LoginRequest findByUsername(String username);

}
