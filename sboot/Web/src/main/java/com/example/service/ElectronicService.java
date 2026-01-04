package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.model.Electronics;
import com.example.repository.ElectronicsRepository;

@Service
public class ElectronicService implements ServiceLayer {
	
	@Autowired
	private ElectronicsRepository electronicsRepository;
	
	@Override
	public List<Electronics> getElectronics() {
		return electronicsRepository.findAll();
	}

	@Override
	public Electronics addElectronic(Electronics e) {
		return electronicsRepository.save(e);
	}

	@Override
	public Electronics getElectronicById(long id) {
		return electronicsRepository.findById(id).get();
	}

	@Override
	public Electronics updateElectronic(Electronics e) {
		return electronicsRepository.save(e);
	}

	@Override
	public String deleteElectronicById(long id) {
		 electronicsRepository.deleteById(id);
		 return "Deleted Successfully";
	}

}
