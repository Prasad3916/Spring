package com.example.demo.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Home;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class HomeController {
	
	 
	
	List<Home>  home=new ArrayList<>(Arrays.asList(new Home(101,"Prasad","Hyd"),
			new Home(102,"Venu","Vij"),
			new Home(103,"Ravi","NTR"),
			new Home(104,"Ramu","Mym"),
			new Home(105,"Raju","Ibm")
			));
	

	    @RequestMapping("/")
//	    @ResponseBody
	    public String homePage() {
	        return "<h1 style=\"color: orange; background-color:black;text-align:center;padding:10px\">WELCOME</h1>";
	    }
	    
	    
	    @GetMapping("/csrfToken")
	    public CsrfToken getCsrfToken(HttpServletRequest request) {
	    	return (CsrfToken)request.getAttribute("_csrf");
	    }
	
	@GetMapping("/getData")
	public List<Home> getData(){
		return home;
	}
	
	@PostMapping("/addData")
	public Home addData(@RequestBody Home home) {
		return home;
	}
	
	
	
	


}
