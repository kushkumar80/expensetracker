package com.nit.expensetracker.entity;

import java.time.LocalDateTime;

import com.nit.expensetracker.enums.Category;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name="expenses")

public class Expense {
	 @Id
	 @GeneratedValue(strategy=GenerationType.IDENTITY)
	 
	 private Long id;
	 
	 private String title;
	 private Double amount;
	 @Enumerated(EnumType.STRING)
	 private Category category;
	 private String description;
	 private LocalDateTime dateTime;
	 private LocalDateTime createdOn;
	 private LocalDateTime updatedOn;
	 
	 @ManyToOne
	 @JoinColumn(name="user_id", nullable=false)
	 private User user;
	 
	 @PrePersist
	 public void prePersist() {
	     createdOn = LocalDateTime.now();
	     updatedOn = LocalDateTime.now();
	 }

	 @PreUpdate
	 public void preUpdate() {
	     updatedOn = LocalDateTime.now();
	 }
	
	 
	 public Expense() {
		 
	 }
	 
	 
	 
	 public Expense(Long id, String title, Double amount, Category category, String description, LocalDateTime dateTime,
			LocalDateTime createdOn, LocalDateTime updatedOn, User user) {
		super();
		this.id = id;
		this.title = title;
		this.amount = amount;
		this.category = category;
		this.description = description;
		this.dateTime = dateTime;
		this.createdOn = createdOn;
		this.updatedOn = updatedOn;
		this.user = user;
	}

	 public Long getId() {
		 return id;
	 }
	 public void setId(Long id) {
		 this.id = id;
	 }
	 public String getTitle() {
		 return title;
	 }
	 public void setTitle(String title) {
		 this.title = title;
	 }
	 public Category getCategory() {
		 return category;
	 }
	 public void setCategory(Category category) {
		 this.category = category;
	 }
	 public Double getAmount() {
		 return amount;
	 }
	 public void setAmount(Double amount) {
		 this.amount = amount;
	 }
	 public String getDescription() {
		 return description;
	 }
	 public void setDescription(String description) {
		 this.description = description;
	 }
	 public LocalDateTime getDateTime() {
		 return dateTime;
	 }
	 public void setDateTime(LocalDateTime dateTime) {
		 this.dateTime = dateTime;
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
	 public User getUser() {
		 return user;
	 }
	 public void setUser(User user) {
		 this.user = user;
	 }
	 
	 
	 
	

}
