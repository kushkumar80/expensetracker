package com.nit.expensetracker.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.nit.expensetracker.enums.Category;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class ExpenseRequest {
	
@NotBlank(message="Title is required")
	private String title;

@NotNull(message="Amount is required")
@Positive(message="Amount must be greater than zero")
private double amount;

@NotNull(message="Category is required")
private Category category;


private String description;

private LocalDate expensedate;
 private Long userId;


public ExpenseRequest() {
	
}
 public ExpenseRequest(String title, double amount, Category category, String description, 
		 LocalDate expensedate, Long userId) {
	 
	 this.title=title;
	 this.amount=amount;
	 this.category=category;
	 this.description=description;
	 this.expensedate=expensedate;
	 this.userId=userId;
 }
 public String getTitle() {
	return title;
 }
 public void setTitle(String title) {
	this.title = title;
 }
 public double getAmount() {
	return amount;
 }
 public void setAmount(double amount) {
	this.amount = amount;
 }
 public String getDescription() {
	return description;
 }
 public void setDescription(String description) {
	this.description = description;
 }
 public Category getCategory() {
	return category;
 }
 public void setCategory(Category category) {
	this.category = category;
 }

 public LocalDate getExpensedate() {
	return expensedate;
}
 public void setExpensedate(LocalDate expensedate) {
	this.expensedate = expensedate;
 }
 public Long getUserId() {
	return userId;
 }
 public void setUserId(Long userId) {
	this.userId = userId;
 }

 
 
	
}
