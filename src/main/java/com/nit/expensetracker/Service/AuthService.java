package com.nit.expensetracker.Service;

import com.nit.expensetracker.dto.LoginRequest;
import com.nit.expensetracker.dto.RegisterRequest;

public interface AuthService {

	
	public String register(RegisterRequest request);
	public String login(LoginRequest request);
}
