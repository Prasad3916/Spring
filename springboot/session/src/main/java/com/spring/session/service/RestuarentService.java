package com.spring.session.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.spring.session.model.Restuarent;
import com.spring.session.repo.RestuarentRepo;

@Service
public class RestuarentService {

	@Autowired
	private RestuarentRepo repo;
	
	public String addUser(Restuarent user) {
		repo.save(user);
		return "user added";
	}
	
	public Restuarent getUserById(int id) {
		Restuarent user = repo.findById(id).orElse(null);
		return user;
	}
	 
	public List<Restuarent> getAllUsers(){
		return repo.findAll();
	}
}
