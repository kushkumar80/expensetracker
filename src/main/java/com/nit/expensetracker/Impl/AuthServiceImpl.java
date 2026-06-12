package com.nit.expensetracker.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.expensetracker.Repository.UserRepository;
import com.nit.expensetracker.Service.AuthService;
import com.nit.expensetracker.dto.LoginRequest;
import com.nit.expensetracker.dto.RegisterRequest;
import com.nit.expensetracker.entity.User;

@Service

public class AuthServiceImpl implements AuthService {
	
	@Autowired
	 private  UserRepository ussr;
	
	//Constructor injection
	//public AuthServiceImpl(UserRepository ussr) {
	//	this.ussr = ussr;
	//}
	 @Override
	
	public String register(RegisterRequest request) {
		 
		 if (ussr.findByEmail(request.getEmail()).isPresent()) {
			 throw new RuntimeException("Email already exists");
		 }
		 
		 User user = new User();
		user.setName(request.getName());
		user.setEmail(request.getEmail());
		user.setPassword(request.getPassword());
		ussr.save(user);
		return "User registered successfully";
	 }

		@Override
	
	 public String login(LoginRequest request) {
		 User user=ussr.findByEmail(request.getEmail()).orElseThrow(()-> 
		           new RuntimeException("User not found"));
		 
		 if (!user.getPassword().equals(request.getPassword())) {
			 throw new RuntimeException("Invalid password");
		 }
		 
		 return "Login successful";

}
	 }
