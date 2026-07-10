package com.nit.expensetracker.dto;

import java.util.Map;

import com.nit.expensetracker.enums.Category;

public class DashboardResponse {
	
	private Double totalExpenses;
	private int  totalTransactions;
	private Map<Category, Double> categoryWiseExpense;
	
	//Non parameterized constructor
	
	public DashboardResponse() {
		}
	public DashboardResponse(Double totalExpenses, int totalTranscations, Map<Category, Double> categoryWiseExpense) {
		this.totalExpenses = totalExpenses;
		this.totalTransactions = totalTranscations;
		this.categoryWiseExpense = categoryWiseExpense;
	}
	public Double getTotalExpenses() {
		return totalExpenses;
	}
	public void setTotalExpenses(Double totalExpenses) {
		this.totalExpenses = totalExpenses;
	}
	
	public int getTotalTransactions() {
		return totalTransactions;
	}
	public void setTotalTransactions(int totalTransactions) {
		this.totalTransactions = totalTransactions;
	}
	public Map<Category, Double> getCategoryWiseExpense() {
		return categoryWiseExpense;
	}
	public void setCategoryWiseExpense(Map<Category, Double> categoryWiseExpense) {
		this.categoryWiseExpense = categoryWiseExpense;
	}
	
	}
	
	
