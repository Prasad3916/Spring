package com.example.demo.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.model.Products;
import com.example.demo.service.ProductService;

@RestController
public class ProductController {

	
	@Autowired
	private ProductService prodService;

	public ProductService getProdService() {
		return prodService;
	}

	public void setProdService(ProductService prodService) {
		this.prodService = prodService;
	}
	
	@RequestMapping("/")
	public List<Products> getProducts(){
		return prodService.getProducts();
	}
	@GetMapping("/product/{id}")
	public Products getProductById(@PathVariable int id) {
		return prodService.getProductById(id);
	}
	
	@PostMapping("/addProduct")
	public String addProduct(@RequestBody Products p) {
		return prodService.addProduct(p);
	}
	
	@PutMapping("/updateProduct")
	public String updateProduct(@RequestBody Products p) {
		return prodService.updateProduct(p);
	}
	
	@DeleteMapping("deleteProduct/{id}")
	public String deleteProductById(@PathVariable int id) {
		return prodService.deleteProduct(id);
	}
	
	
}
