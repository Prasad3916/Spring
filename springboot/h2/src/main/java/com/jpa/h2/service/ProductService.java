package com.jpa.h2.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.jpa.h2.model.Product;
import com.jpa.h2.repository.ProductRepo;
@Service
public class ProductService {
	@Autowired
	ProductRepo pr;
	 public List<Product> getProducts(){
		 return pr.findAll();
	 }
	 public Product getProductById(int id) {
		 return pr.findById(id).orElse(new Product("No Product Found"));
	 }
	 public String addProduct(Product p) {
		 pr.save(p);
		 return "Product Added";
	 }
	 public String updateProduct(Product p) {
		 pr.save(p);
		 return "Product Update";
	 }
	 public String deleteProduct(int id) {
		 pr.deleteById(id);
		 return "Product Deleted Successfully";
	 }
}