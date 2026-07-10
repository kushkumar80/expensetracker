package com.nit.expensetracker.security;
 import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.nit.expensetracker.Repository.UserRepository;
import com.nit.expensetracker.entity.User;

@Service
public class CustomUserDetailsService implements UserDetailsService {
	
	
	private final UserRepository ussr;
	public CustomUserDetailsService(UserRepository ussr) {
		this.ussr = ussr;
	}
	

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
	
		User user=ussr.findByEmail(email)
				.orElseThrow(()->
		        new UsernameNotFoundException("User not found with email: " + email));
		
		return org.springframework.security.core.userdetails.User.builder()
				.username(user.getEmail())
				.password(user.getPassword())
				.authorities("ROLE_USER") // You can set roles based on your requirements
				.build();
	}



}
