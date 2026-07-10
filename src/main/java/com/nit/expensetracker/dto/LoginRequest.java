package com.nit.expensetracker.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class LoginRequest {
	
	@Email(message = "Invalid email format")
	@Pattern(
		    regexp = "^[A-Za-z0-9+_.-]+@gmail\\.com$",
		    message = "Please enter a valid Gmail address")
	String email;
	@NotBlank(message = "Password is required")
	@Size(min = 6, message = "Password must be at least 6 characters long")
	String password;
	
	public LoginRequest() {
		
	}
	public LoginRequest(String email, String password) {
		this.email = email;
		this.password = password;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	

}
