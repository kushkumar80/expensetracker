 package com.nit.expensetracker.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.expensetracker.entity.Expense;
import com.nit.expensetracker.entity.User;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
	
	List<Expense> findByUser(User user);
	
	Optional<Expense> findByIdAndUser(Long id, User user);
	
	void deleteByIdAndUserId(Long id, User user);
	

}
