package com.jpa.ecommerce.service;
import java.io.IOException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.jpa.ecommerce.model.Products;
import com.jpa.ecommerce.repository.ProductRepo;
@Service
public class ProductService {
	
	@Autowired
	ProductRepo pr;
	 public List<Products> getProducts(){
		 return pr.findAll();
	 }
	 
	 public Products getProductById(int id) {
		 return pr.findById(id).orElse(new Products());
	 }
	 
	 public ResponseEntity<?> addImageProduct(Products prod,MultipartFile image) throws IOException {
		try {
			 prod.setImageFileName(image.getOriginalFilename());
			 prod.setImageType(image.getContentType());
			 prod.setImageBytes(image.getBytes()); 
			 pr.save(prod);
			 return new ResponseEntity<>(prod,HttpStatus.CREATED);
		} 
		catch(Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	 }
	 
	 public String addMultipleProducts(List<Products> prod) {
		 pr.saveAll(prod);
		 return "Uploaded";
	 }
	 
	 public String updateProduct(Products p) {
		 pr.save(p);
		 return "Product Update";
	 }
	 
	 public String deleteProduct(int id) {
		 pr.deleteById(id);
		 return "Product Deleted Successfully";
	 }
}
