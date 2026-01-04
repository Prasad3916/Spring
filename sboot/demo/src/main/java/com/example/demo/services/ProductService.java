package com.example.demo.services;
import com.example.demo.model.Product;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
 
@Service
public class ProductService {
	
	List<Product> products = new ArrayList<>(Arrays.asList(
		    new Product(101, "Apple MacBook", 999999),
		    new Product(102, "Ferari", 98989329),
		    new Product(103, "Apple 17 Pro Max", 189999)
		));

	public List<Product> getProducts(){
		return products;
	}
	 
	public Product getProduct(int pId) {
		return products.stream()
				.filter(p->p.getProductId()==pId)
				.findFirst().orElseGet(()->new Product());
	}
	
	public void addProduct(Product p){
		products.add(p);
	} 
	

}
