package com.nit.expensetracker.dto;

import java.util.Map;

import com.nit.expensetracker.enums.Category;

public class DashboardResponse {
	
	private Double totalExpenses;
	private Long totalCount;
	private Map<Category, Double> categoryWiseExpense;
	
	//Non parameterized constructor
	
	public DashboardResponse() {
		}
	public DashboardResponse(Double totalExpenses, Long totalCount, Map<Category, Double> categoryWiseExpense) {
		this.totalExpenses = totalExpenses;
		this.totalCount = totalCount;
		this.categoryWiseExpense = categoryWiseExpense;
	}
	public Double getTotalExpenses() {
		return totalExpenses;
	}
	public void setTotalExpenses(Double totalExpenses) {
		this.totalExpenses = totalExpenses;
	}
	public Long getTotalCount() {
		return totalCount;
	}
	public void setTotalCount(Long totalCount) {
		this.totalCount = totalCount;
	}
	public Map<Category, Double> getCategoryWiseExpense() {
		return categoryWiseExpense;
	}
	public void setCategoryWiseExpense(Map<Category, Double> categoryWiseExpense) {
		this.categoryWiseExpense = categoryWiseExpense;
	}
	
	

}
