package com.demo.SpringExSecurity.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.demo.SpringExSecurity.model.Student;
import com.demo.SpringExSecurity.model.UserPrincipal;
import com.demo.SpringExSecurity.repository.StudentRepo;

@Service
public class UserDataService implements UserDetailsService{
 
	@Autowired 
	StudentRepo repo; 
	 
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		Student student=repo.findByUsername(username);
		if(student==null) {
			System.out.println("user not found");
			  throw new UsernameNotFoundException("user Not found");
		} 
		return new UserPrincipal(student);
	}
	

	
}
