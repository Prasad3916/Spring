package com.spring.session.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
//import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import jakarta.servlet.http.HttpServletResponse;

@Configuration
@EnableWebSecurity  
@EnableMethodSecurity(prePostEnabled = true)
public class SpringConfig { 
	
	@Autowired
	private UserDetailsService userDetailsService;
	
	@SuppressWarnings({"removal"})
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity security) throws Exception {
		 security
			    .cors()
		        .and()
		        .csrf().disable()
		        .authorizeHttpRequests()
		            .requestMatchers("/login","/custom-login",
		            		"/restaurent/adduser","/rest-login").permitAll()
		            .anyRequest().authenticated()
		        .and()
		        .logout()
		            .logoutUrl("/logout")
		            .logoutSuccessHandler((request, response, authentication) -> {
		                response.setStatus(HttpServletResponse.SC_OK);
		            });
		 return security.build();
	} 

	 
//	@Bean
//	public UserDetailsService userDetailsService() {
//		@SuppressWarnings("deprecation")
//		UserDetails user1=User.
//				withDefaultPasswordEncoder()
//				.username("Prasad")
//				.password("123")
//				.roles("admin").
//				build();
//		
//		@SuppressWarnings("deprecation")
//		UserDetails user2=User
//				.withDefaultPasswordEncoder()
//				.username("Venu").password("123")
//				.roles("Admin")
//				.build();
//		return  new InMemoryUserDetailsManager(user1,user2);
//	} 
	
	@SuppressWarnings("deprecation")
	@Bean
	public AuthenticationProvider authenticationProvider() {
		DaoAuthenticationProvider dao= new DaoAuthenticationProvider();
		dao.setPasswordEncoder(NoOpPasswordEncoder.getInstance());
		dao.setUserDetailsService(userDetailsService);
		return dao;
	}
	 
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) 
			throws Exception {
		return config.getAuthenticationManager();
	}

}
