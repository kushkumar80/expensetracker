package com.nit.expensetracker.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ExpenseResponse {
	
	private Long id;
	private String description;
	private Double amount;
	private String category;
	private LocalDate expensedate;
	private LocalDateTime createdOn;
	private LocalDateTime updatedOn;
	private Long userId;
	private String userName;
	public ExpenseResponse() {
		
	}
	public ExpenseResponse(Long id, String description, Double amount, String category, LocalDate expensedate, 
			LocalDateTime createdOn, LocalDateTime updatedOn, Long userId,String userName) {
		this.id = id;
		this.description = description;
		this.amount = amount;
		this.category = category;
		this.expensedate = expensedate;
			this.createdOn = createdOn;
			this.updatedOn = updatedOn;
			this.userId=userId;
			this.userName= userName;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	
	public LocalDate getExpensedate() {
		return expensedate;
	}
	public void setExpensedate(LocalDate expensedate) {
		this.expensedate = expensedate;
	}
	public LocalDateTime getCreatedOn() {
		return createdOn;
	}
	public void setCreatedOn(LocalDateTime createdOn) {
		this.createdOn = createdOn;
	}
	public LocalDateTime getUpdatedOn() {
		return updatedOn;
	}
	public void setUpdatedOn(LocalDateTime updatedOn) {
		this.updatedOn = updatedOn;
		
		
	}
	
	
	
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	

}
