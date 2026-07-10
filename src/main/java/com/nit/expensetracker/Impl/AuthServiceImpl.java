package com.nit.expensetracker.Impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.AbstractPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.nit.expensetracker.Repository.UserRepository;
import com.nit.expensetracker.Service.AuthService;
import com.nit.expensetracker.dto.LoginRequest;
import com.nit.expensetracker.dto.RegisterRequest;
import com.nit.expensetracker.dto.UserResponse;
import com.nit.expensetracker.entity.User;
import com.nit.expensetracker.exception.UserAlreadyExistsException;
import com.nit.expensetracker.security.JwtResponse;
import com.nit.expensetracker.security.JwtUtil;

@Service

public class AuthServiceImpl implements AuthService {
	
	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired
	 private  UserRepository ussr;
	@Autowired
	private  PasswordEncoder passwordEncoder;
	
	//Constructor injection
	//public AuthServiceImpl(UserRepository ussr) {
	//	this.ussr = ussr;
	//}
	 @Override
	
	public String register(RegisterRequest request) {
		 
		 if (ussr.findByEmail(request.getEmail()).isPresent()) {
			 throw new UserAlreadyExistsException("Email already exists");
		 }
		 
		 User user = new User();
		user.setName(request.getName());
		user.setEmail(request.getEmail());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		ussr.save(user);
		return "User registered successfully";
	 }

		@Override
	
	 public JwtResponse login(LoginRequest request) {
		 User user=ussr.findByEmail(request.getEmail()).orElseThrow(()-> 
		           new RuntimeException("User not found"));
		 
		 if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
			    throw new RuntimeException("Invalid password");
			}
		 String token = jwtUtil.generateToken(user.getEmail());
		 
		 
		 return new JwtResponse(token,"Bearer");
			
			
		}

		@Override
		public List<UserResponse> getAllUsers() {
			
			return ussr.findAll().stream()
					.map(user -> new UserResponse(user.getId(), user.getName(), user.getEmail()))
					.toList();
		}
	 }
