package com.web.json.controller;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.web.json.model.Home;
@Controller
@RequestMapping("/home")
public class HomeController {
   
	@Autowired 
	Home home;
	List<Home> list=new ArrayList<>( Arrays.asList(
			new Home(101,"faith in god","Prasad"),
			new Home(102,"be stronger","venu"),
			new Home(103,"dont take pressure","ameer"),
			new Home(104,"fight for what you want","subhash"),
			new Home(105,"things will happen at right time","pavan")
			));
	
	@GetMapping("/api")
	@ResponseBody
	public List<Home> getHomes() {
		return list;
	}
	
	@GetMapping("/{id}")
	@ResponseBody
	public Home getHome(@PathVariable int id) {
		return list.stream()
				.filter(e->e.getId()==id)
				.findFirst()
				.orElse(new Home(0,"dhorakaledhu","!"));
						
	}
	 
	@PostMapping("/addhome")
	@ResponseBody
	public List<Home> addHome(@RequestBody Home home) {
		list.add(home);
		return list;
	}
	
	@PutMapping("/updatehome/{id}")
	@ResponseBody
	public List<Home> updateHome(@PathVariable int id,@RequestBody Home home) {
		
		Home h=list.stream()
				.filter(e->e.getId()==id)
				.findFirst()
				.orElse(new Home(0,"dhorakaledhu","!"));
		list.remove(h);
		list.add(home);
		return list; 
	}
	
	@PatchMapping("/modifyhome/{id}")
	@ResponseBody
	public List<Home> modifyHome(@PathVariable int id,@RequestBody Home home) {
		Home h=list.stream()
				.filter(e->e.getId()==id)
				.findFirst()
				.orElse(new Home(0,"dhorakaledhu","!"));
		h.setQuote(home.getQuote());
		return  list;
	} 
	
	@DeleteMapping("/deletehome/{id}") 
	@ResponseBody
	public Home deleteHome(@PathVariable int id) {
		Home h=list.stream() 
				.filter(e->e.getId()==id).findFirst().orElse(new Home(0,"em levu ha id "+id+" tho","!"));
		list.remove(h);
		return h;
	}
}