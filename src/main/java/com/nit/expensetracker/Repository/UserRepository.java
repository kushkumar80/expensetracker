package com.nit.expensetracker.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.expensetracker.entity.User;

public interface UserRepository  extends JpaRepository<User, Long> {
	Optional<User> findByEmail(String email);

}