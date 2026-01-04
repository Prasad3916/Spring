package com.api.json.controller;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.api.json.entity.Product;
@Controller
public class ControllerImpl {
	List<Product> prod=Arrays.asList(
			new Product(101,"Laptop","Hp"),
			new Product(102,"Laptop","Acer"),
			new Product(103,"Printer","Samsung"),
			new Product(104,"Washingmachine","Lg"),
			new Product(105,"Mobile","One Plus Nord Ce 3 5G")
			);
	
	@RequestMapping("/")
	@ResponseBody
	public List<Product> getString() {
		return prod;
	} 
}