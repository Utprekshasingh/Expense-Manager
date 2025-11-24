package com.expenseManager.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.expenseManager.dto.UpdateExpenseDTO;
import com.expenseManager.entity.Expense;
import com.expenseManager.service.ExpenseService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/expense")
public class ExpenseController {

	@Autowired
	private ExpenseService expenseService;
	
	@PostMapping("/save")
	public ResponseEntity<Expense> save(@Valid @RequestBody Expense expense){
		return ResponseEntity.ok(expenseService.save(expense));
	}
	
	@GetMapping
	public ResponseEntity<List<Expense>> getAll(){
		return ResponseEntity.ok(expenseService.getAll());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Expense> getbyId(@PathVariable int id){
		return ResponseEntity.ok(expenseService.getById(id));
	}

	//Edit expense by id
	@PutMapping("/{id}")
	public ResponseEntity<Expense> editbyId(@PathVariable int id, @Valid @RequestBody UpdateExpenseDTO dto){
		return ResponseEntity.ok(expenseService.updateExpense(id, dto));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deletebyId(@PathVariable int id){
		return ResponseEntity.ok(expenseService.deleteExpense(id));
	}
	
	@GetMapping("/summary")
	public ResponseEntity<Map<String,Double>> getSummary(@RequestParam int year, @RequestParam int month){
		return ResponseEntity.ok(Map.of("Total Expense for this month",expenseService.getSummary(year, month)));
	}

}

