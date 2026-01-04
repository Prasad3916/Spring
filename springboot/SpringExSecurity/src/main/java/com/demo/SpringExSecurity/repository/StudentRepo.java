package com.demo.SpringExSecurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.SpringExSecurity.model.Student;

public interface StudentRepo extends JpaRepository<Student, Integer>{
	
	public Student findByUsername(String username);

}
