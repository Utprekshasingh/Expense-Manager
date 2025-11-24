package com.expenseManager.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.expenseManager.dto.UpdateExpenseDTO;
import com.expenseManager.entity.Expense;
import com.expenseManager.repository.ExpenseRepository;

@Service
public class ExpenseServiceImpl implements ExpenseService{

	@Autowired
	private ExpenseRepository repo;
	
	@Override
	public Expense save(Expense expense) {
		return repo.save(expense);
	}

	@Override
	public List<Expense> getAll() {
		return repo.findAll();
	}

	@Override
	public Expense getById(int id) {
		return repo.findById(id).orElseThrow();
	}

	@Override
	public Double getSummary(int year, int month) {
		LocalDate start = LocalDate.of(year, month, 1);
	    LocalDate end = start.withDayOfMonth(start.lengthOfMonth());
	    
	    List<Expense> expenses = repo.findByDateBetween(start, end);
	    
	    double total = expenses.stream().mapToDouble(Expense::getAmount).sum();
		return total;
	}

	@Override
	public Expense updateExpense(int id, UpdateExpenseDTO dto) {
		Expense expense = repo.findById(id).orElseThrow();
		expense.setTitle(dto.getTitle());
		expense.setAmount(dto.getAmount());
		expense.setDate(dto.getDate());
		return repo.save(expense);
	}

	@Override
	public String deleteExpense(int id) {
		if(!repo.existsById(id)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Expense not found");
		}
		else {
		repo.deleteById(id);
		return "Expense deleted successfully!!";
		}
	}

}
