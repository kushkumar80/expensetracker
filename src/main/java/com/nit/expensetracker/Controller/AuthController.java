package com.nit.expensetracker.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.expensetracker.Service.AuthService;
import com.nit.expensetracker.dto.LoginRequest;
import com.nit.expensetracker.dto.RegisterRequest;
import com.nit.expensetracker.dto.UserResponse;
import com.nit.expensetracker.security.JwtResponse;

import jakarta.validation.Valid;

@RestController 
@RequestMapping("/api/auth")

public class AuthController {	
	
	private final  AuthService authService;
	
	//Constructor injection 
	//we can use @Autowired on constructor or we can omit it as Spring will automatically detect it for 
	//dependency injection
	
	public AuthController(AuthService authService) {
		this.authService = authService;
	}

	
	@RequestMapping("/test")
	public String test() {
		
		return " Hello World ";
		
	}
	@PostMapping("/Register")
	public ResponseEntity<String> register(@Valid @RequestBody RegisterRequest  request){
		
		String response= authService.register(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
				
		}
	
	
	@PostMapping("/Login")
	public ResponseEntity<JwtResponse> login(@Valid @RequestBody LoginRequest request){
		
		return ResponseEntity.ok(authService.login(request));
}
		
		@GetMapping("/allusers")
		public ResponseEntity<List<UserResponse>> getAllUsers() {
			List<UserResponse> users = authService.getAllUsers();
			return ResponseEntity.ok(users);
		}
}
		
	


