package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Product; 
import com.example.demo.services.ProductService;
@RestController
public class ProductController {

	@Autowired 
	private ProductService productService;

	public ProductService getProductService() {
		return productService;
	}

	public void setProductService(ProductService productService) {
		this.productService = productService;
	}
	@GetMapping("/products")
	public 	List<Product> getProducts() {
		return productService.getProducts();
	}

	@GetMapping("/products/{pId}")
	public Product getProduct(@PathVariable int pId) {
		return productService.getProduct(pId);
	}
	
	@PostMapping("/products/addProduct")
	public void postProduct(@RequestBody Product product){
		productService.addProduct(product);
	}
	
//	@GetMapping("/products/delete{pId}")
//	public List<Product> getUpdatedProducts(@PathVariable int pId){
//		productService.deleteProduct(pId);
//		return productService.getProducts();
//	}

	
	
	
	
	
}
