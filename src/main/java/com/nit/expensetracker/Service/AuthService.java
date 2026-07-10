package com.nit.expensetracker.Service;

import java.util.List;

import com.nit.expensetracker.dto.LoginRequest;
import com.nit.expensetracker.dto.RegisterRequest;
import com.nit.expensetracker.dto.UserResponse;
import com.nit.expensetracker.security.JwtResponse;

public interface AuthService {

	
	public String register(RegisterRequest request);
	public JwtResponse login(LoginRequest request);
	public List<UserResponse> getAllUsers();
}
