package com.nit.expensetracker.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
import com.nit.expensetracker.entity.Expense;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/expenses")

public class ExpenseController {
	
	private final ExpenseService expenseservice;
	
	public ExpenseController(ExpenseService expenseservice) {
		this.expenseservice=expenseservice;
	}
	
	@PostMapping("/addexpense")
	public ResponseEntity<ExpenseResponse>addExpense(@Valid @RequestBody ExpenseRequest request){
		
		ExpenseResponse response= expenseservice.addExpense(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@GetMapping("/{id}")
	
	public ResponseEntity<ExpenseResponse> getExpenseById(@PathVariable Long id ){
		
		ExpenseResponse response= expenseservice.getExpenseById(id);
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/allexpenses")
	public ResponseEntity<List<ExpenseResponse>>getAllexpenses(){
		
		List<ExpenseResponse> expenses= expenseservice.getAllExpenses();
		return ResponseEntity.ok(expenses);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<ExpenseResponse> updateExpense(@PathVariable Long id, @Valid @RequestBody ExpenseRequest request){
		
		ExpenseResponse response= expenseservice.updateExpense(id, request);
		return ResponseEntity.ok(response);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteExpense(@PathVariable Long id){
		
		String response= expenseservice.deleteExpense(id);
		return ResponseEntity.ok(response);
	}
	

}
