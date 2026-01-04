package com.example.controller;
import java.util.List;

//import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.model.Electronics;
import com.example.service.ElectronicService;
@Controller
public class ElectronicsController {
	@Autowired
	private ElectronicService electronicService;
	@RequestMapping("/")
	public String homePage(Model model){
		List<Electronics> electronics=electronicService.getElectronics();
		model.addAttribute("electronics",electronics);
		return "index";
	}
	@GetMapping("/getProducts")
	@ResponseBody
	public List<Electronics> getElectronics(){
		List<Electronics> electronics=electronicService.getElectronics();
		return electronics;
	}
	@PostMapping("/addProduct")
	public Electronics addElectronic(@RequestBody Electronics e) {
		return electronicService.addElectronic(e);
	} 
	public Electronics getElectronicById(long id) {
		return electronicService.getElectronicById(id);
	}

	public Electronics updateElectronic(Electronics e) {
		return electronicService.updateElectronic(e);
	}
	public String deleteElectronicById(long id) {
		return electronicService.deleteElectronicById(id);
	}
}
