package com.jpa.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jpa.ecommerce.model.Products;

public interface ProductRepo extends JpaRepository<Products, Integer>{

}
