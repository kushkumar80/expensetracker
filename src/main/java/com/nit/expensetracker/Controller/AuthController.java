package com.nit.expensetracker.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.expensetracker.Service.AuthService;
import com.nit.expensetracker.dto.LoginRequest;
import com.nit.expensetracker.dto.RegisterRequest;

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
	public ResponseEntity<String> login(@Valid @RequestBody LoginRequest request){
		
		String response= authService.login(request);
		return ResponseEntity.ok(response);
}
}
		
		
		
	


