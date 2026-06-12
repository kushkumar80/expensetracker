package com.nit.expensetracker.Impl;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.nit.expensetracker.Repository.ExpenseRepository;
import com.nit.expensetracker.Service.DashboardService;
import com.nit.expensetracker.dto.DashboardResponse;
import com.nit.expensetracker.entity.Expense;
import com.nit.expensetracker.enums.Category;

@Service

public class DashboardServiceImpl implements DashboardService {
	
	private final ExpenseRepository exprepo;
	
	public DashboardServiceImpl(ExpenseRepository exprepo) {
		this.exprepo = exprepo;
	}
	
	@Override
	 public DashboardResponse getDashboardData() {
		
		//fetch all expenses from database
		List <Expense> expenses = exprepo.findAll();
		
		
		//Total expenses calculation using stream API
		double totalExpenses= expenses.stream().
				mapToDouble(Expense::getAmount).sum();
		
	//	calculate total count of expenses
		Long totalCount=exprepo.count();
		
		//Using enum Category to calculate expenses by category
		
		Map<Category,Double> categoryWiseExpense=new EnumMap<>(Category.class);
		
		for(Expense expense: expenses) {
			categoryWiseExpense.merge(expense.getCategory(), expense.getAmount(), Double::sum);
		}
		
		//return DTO
		return new DashboardResponse(totalExpenses, totalCount, categoryWiseExpense);
		
		
		
		
		
	}
	

}
