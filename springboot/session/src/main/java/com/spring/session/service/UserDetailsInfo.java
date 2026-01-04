package com.spring.session.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.spring.session.model.LoginRequest;
import com.spring.session.model.LoginRequestDetails;
import com.spring.session.model.RestauarentDetails;
import com.spring.session.model.Restuarent;
import com.spring.session.repo.LoginRequestRepo;
import com.spring.session.repo.RestuarentRepo;

@Service
public class UserDetailsInfo implements UserDetailsService {

	@Autowired
	private LoginRequestRepo repo;
	
	@Autowired
	private RestuarentRepo rrepo;
	
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	    LoginRequest user = repo.findByUsername(username);
	    Restuarent user2=rrepo.findByUsername(username);
	    if (user == null && user2==null) {
	        throw new UsernameNotFoundException("User not found");
	    }
	    if(user!=null)
	    		return new LoginRequestDetails(user);
	    return new RestauarentDetails(user2); 
	}


}