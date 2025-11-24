package com.expenseManager.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.expenseManager.entity.Expense;

public interface ExpenseRepository extends JpaRepository<Expense, Integer>{

	List<Expense> findByDateBetween(LocalDate start, LocalDate end);

}
