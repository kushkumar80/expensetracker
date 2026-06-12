package com.nit.expensetracker.Service;

import java.util.List;

import com.nit.expensetracker.dto.ExpenseRequest;
import com.nit.expensetracker.dto.ExpenseResponse;

public interface ExpenseService {
	
	public ExpenseResponse addExpense(ExpenseRequest request);
	public ExpenseResponse getExpenseById(Long id);
	public List<ExpenseResponse> getAllExpenses();
	public ExpenseResponse updateExpense(Long id, ExpenseRequest request);
	public String deleteExpense(Long id);

}
