package com.jpa.ecommerce.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.jpa.ecommerce.model.Products;
import com.jpa.ecommerce.service.ProductService;

@RestController
@RequestMapping("/api")
public class ProductController {
	@Autowired
	ProductService ps; 
	@GetMapping("/products")
	@CrossOrigin
	public ResponseEntity<List<Products>> getProducts(){
		return new ResponseEntity<>(ps.getProducts(),HttpStatus.ACCEPTED);
	}
	
	@GetMapping("/{id}")
	public Products getProductById(@PathVariable int id) {
		return ps.getProductById(id);
	}
	
	@PostMapping("/addmultipleproducts")
	public String addMulitpleProduct(@RequestBody List<Products> prod) {
		return ps.addMultipleProducts(prod); 
	}
	
	@PutMapping("/updateproduct")
	public String updateProduct(@RequestBody Products prod) {
		return ps.updateProduct(prod);
	}
	
	@DeleteMapping("/deleteproduct/{id}") 
	public String deleteProduct(@PathVariable int id) { 
		return ps.deleteProduct(id);
	}
	
	@PostMapping("/product") 
	@CrossOrigin
	public ResponseEntity<?> addImageProduct(
	    @RequestPart("product") Products product, 
	    @RequestPart("image") MultipartFile image) {
	    try {
	        return ps.addImageProduct(product, image);
	    } catch (Exception e) {
	        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	}
	@GetMapping("/product/{id}/image")
	@CrossOrigin
	public ResponseEntity<byte[]> getImage(@PathVariable int id){
		Products prod=ps.getProductById(id);
		byte[] imagefile=prod.getImageBytes();
		return ResponseEntity.ok()
//				.contentType(MediaType.valueOf(prod.getImageType()))
				.body(imagefile);
	}
	
	

}