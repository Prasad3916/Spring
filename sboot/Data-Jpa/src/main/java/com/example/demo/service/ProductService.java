package com.example.demo.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.model.Products;
import com.example.demo.repository.ProductRepo;
@Service
public class ProductService {
	
	@Autowired
	private ProductRepo repo;
	public ProductRepo getRepo() {
		return repo;
	}
	public void setRepo(ProductRepo repo) {
		this.repo = repo;
	}
	public List<Products> getProducts(){
		return repo.findAll();
	}
	public Products getProductById(int id){
		return repo.findById(id).orElse(new Products());
	}
	public String addProduct(Products p) {
		repo.save(p); 
		return "Added";
	}
	public String updateProduct(Products p) {
		repo.save(p);
		return "Product Updated Successfully"; 
	}
	public String deleteProduct(int id) {
	    repo.deleteById(id);
	    return "Product Deleted Successfully";
	}
}
