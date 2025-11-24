package com.expenseManager.service;

import java.util.List;
import java.util.Optional;

import org.jspecify.annotations.Nullable;

import com.expenseManager.dto.UpdateExpenseDTO;
import com.expenseManager.entity.Expense;

public interface ExpenseService {

	Expense save(Expense expense);
	List<Expense> getAll();
	Expense getById(int id);
	Double getSummary(int year, int month);
	Expense updateExpense(int id, UpdateExpenseDTO dto);
    String deleteExpense(int id);
}
