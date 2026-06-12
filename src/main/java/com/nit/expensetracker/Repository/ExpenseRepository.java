 package com.nit.expensetracker.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.expensetracker.entity.Expense;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
	
	

}
