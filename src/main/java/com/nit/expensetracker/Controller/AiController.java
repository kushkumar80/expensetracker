package com.nit.expensetracker.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.expensetracker.Service.AiService;
import com.nit.expensetracker.dto.AiResponse;

@RestController

@RequestMapping("/api/ai")

public class AiController {
	
	private final AiService aiService;
	
	public AiController(AiService aiService) {
		this.aiService = aiService;
	}
	@GetMapping("/insights")
	
	public ResponseEntity<AiResponse>getInsights(Authentication authentication){
		String email = authentication.getName();
		return ResponseEntity.ok(aiService.generateInsights(email));
	}
	

}
