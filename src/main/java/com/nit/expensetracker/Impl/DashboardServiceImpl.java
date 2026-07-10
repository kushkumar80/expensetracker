package com.nit.expensetracker.Impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.nit.expensetracker.Repository.ExpenseRepository;
import com.nit.expensetracker.Repository.UserRepository;
import com.nit.expensetracker.Service.DashboardService;
import com.nit.expensetracker.dto.DashboardResponse;
import com.nit.expensetracker.entity.Expense;
import com.nit.expensetracker.entity.User;
import com.nit.expensetracker.enums.Category;

@Service

public class DashboardServiceImpl implements DashboardService {
	
	private final ExpenseRepository exprepo;
	private final UserRepository ussr;
	
	public DashboardServiceImpl(ExpenseRepository exprepo, UserRepository ussr) {
		this.exprepo = exprepo;
		this.ussr = ussr;

	}
	
	@Override
	 public DashboardResponse getDashboardData(String email ) {
		
		User user = ussr.findByEmail(email).orElseThrow(() 
				-> new RuntimeException("User not found with email"));
		
		List<Expense> expenses = exprepo.findByUser(user);
		
		Double totalExpenses = 0.0;
		
		Map<Category,Double>CategoryWiseExpense = new HashMap<>();
		 for (Expense expense : expenses) {
	            totalExpenses += expense.getAmount();
	           Category category= expense.getCategory();
	            CategoryWiseExpense.put(category, CategoryWiseExpense.getOrDefault(category, 0.0)
	            		+ expense.getAmount());
	        }
		 
		 DashboardResponse response = new DashboardResponse();
		 response.setTotalExpenses(totalExpenses);
		 response.setCategoryWiseExpense(CategoryWiseExpense);
		 response.setTotalTransactions(expenses.size());
	return response;
	}
}
