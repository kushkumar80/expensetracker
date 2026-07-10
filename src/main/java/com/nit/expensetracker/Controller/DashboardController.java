package com.nit.expensetracker.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.expensetracker.Service.DashboardService;
import com.nit.expensetracker.dto.DashboardResponse;

@RestController
@RequestMapping("/api/dashboard")

public class DashboardController {
	
	@RequestMapping("/testing")
	public String test() {
		
		return "Dashboard API is working";
	}
	
	private final DashboardService dashboardService;
	
	public DashboardController(DashboardService dashboardService) {
		this.dashboardService = dashboardService;
	}
	
	@GetMapping("/summary")
	public ResponseEntity<DashboardResponse> getDashboard(Authentication authentication) {
		 
		String email = authentication.getName(); // Get the email of the authenticated user
		DashboardResponse response = dashboardService.getDashboardData( email);
		return ResponseEntity.ok(response);
	}
	

}
