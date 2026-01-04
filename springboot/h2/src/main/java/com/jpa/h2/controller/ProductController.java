package com.jpa.h2.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.jpa.h2.model.Product;
import com.jpa.h2.service.ProductService;
@RestController
public class ProductController {
	@Autowired
	ProductService ps;
	@GetMapping("/")
	public List<Product> getProducts(){
		return ps.getProducts();
	}
	@GetMapping("/{id}")
	public Product getProductById(@PathVariable int id) {
		return ps.getProductById(id);
	}
	@PostMapping("/addproduct")
	public String addProduct(@RequestBody Product prod) {
		return ps.addProduct(prod);
	}
	@PutMapping("/updateproduct")
	public String updateProduct(@RequestBody Product prod) {
		return ps.updateProduct(prod);
	}
	@DeleteMapping("/deleteproduct/{id}")
	public String deleteProduct(@PathVariable int id) { 
		return ps.deleteProduct(id);
	}
}