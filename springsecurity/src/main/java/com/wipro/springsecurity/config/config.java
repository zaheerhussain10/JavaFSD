package com.wipro.springsecurity.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;

@Configuration
@EnableWebSecurity
public class config {
	
	
			@Autowired
			UserDetailsService   userDetailsService;
	
	
	/*
	 * @Bean public UserDetailsService getUserDetailsService() {
	 * 
	 * 
	 * List<UserDetails> userList = new ArrayList<UserDetails>();
	 * 
	 * userList.add(User.withDefaultPasswordEncoder().username("spiderman").password
	 * ("web").roles("USER").build());
	 * 
	 * userList.add(User.withDefaultPasswordEncoder().username("javeed").password(
	 * "tiger").roles("ADMIN").build());
	 * 
	 * return new InMemoryUserDetailsManager(userList);
	 * 
	 * }
	 */
	

			
				@Bean
			public     AuthenticationProvider   getAuthProvider() {
				
				
				DaoAuthenticationProvider dao = new DaoAuthenticationProvider();
				
				dao.setUserDetailsService(userDetailsService);
				dao.setPasswordEncoder(NoOpPasswordEncoder.getInstance());
				
				//dao.setPasswordEncoder(new BCryptPasswordEncoder());
				return  dao;
				
			}
			
}