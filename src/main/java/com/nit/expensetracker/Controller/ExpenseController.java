package com.nit.expensetracker.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.expensetracker.Service.ExpenseService;
import com.nit.expensetracker.dto.ExpenseRequest;
import com.nit.expensetracker.dto.ExpenseResponse;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/expenses")
@SecurityRequirement(name="bearerAuth")

public class ExpenseController {
	
	private final ExpenseService expenseservice;
	
	public ExpenseController(ExpenseService expenseservice) {
		this.expenseservice=expenseservice;
	}
	
	@PostMapping("/addexpense")
	public ResponseEntity<ExpenseResponse>addExpense(@Valid @RequestBody ExpenseRequest request, Authentication authentication){
		
		String email= authentication.getName();
		ExpenseResponse response= expenseservice.addExpense(request, email);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@GetMapping("/{id}")
	
	public ResponseEntity<ExpenseResponse> getExpenseById(@PathVariable Long id, Authentication authentication){
		
		String email= authentication.getName();
		ExpenseResponse response= expenseservice.getExpenseById(id, email);
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/allexpenses")
	public ResponseEntity<List<ExpenseResponse>>getAllexpenses( Authentication authentication){
		String email= authentication.getName();
		List<ExpenseResponse> expenses= expenseservice.getAllExpenses(email);
		return ResponseEntity.ok(expenses);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<ExpenseResponse> updateExpense(@PathVariable Long id, @Valid @RequestBody ExpenseRequest request, Authentication authentication){
		String email= authentication.getName();
		ExpenseResponse response= expenseservice.updateExpense(id, request, email);
		return ResponseEntity.ok(response);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteExpense(@PathVariable Long id, Authentication authentication){
		String email= authentication.getName();
	 expenseservice.deleteExpense(id,email);
		return ResponseEntity.ok("Expense deleted successfully");
	}
	

}
