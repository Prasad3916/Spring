package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.model.Electronics;

public interface ElectronicsRepository extends JpaRepository<Electronics, Long>{

}
