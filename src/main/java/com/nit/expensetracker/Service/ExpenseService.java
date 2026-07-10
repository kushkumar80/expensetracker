package com.nit.expensetracker.Service;

import java.util.List;

import com.nit.expensetracker.dto.ExpenseRequest;
import com.nit.expensetracker.dto.ExpenseResponse;

public interface ExpenseService {
	
	public ExpenseResponse addExpense(ExpenseRequest request,String email);
	public ExpenseResponse getExpenseById(Long id, String email);
	public List<ExpenseResponse> getAllExpenses(String email);
	public ExpenseResponse updateExpense(Long id, ExpenseRequest request, String email);
	public void deleteExpense(Long id,String email);

}
