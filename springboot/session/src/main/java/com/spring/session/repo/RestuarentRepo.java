package com.spring.session.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.session.model.Restuarent;

public interface RestuarentRepo extends JpaRepository<Restuarent, Integer>{

	public Restuarent findByUsername(String username);

}
