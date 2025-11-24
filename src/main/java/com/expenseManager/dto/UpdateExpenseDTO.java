package com.expenseManager.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

//We make DTO to update values for security reasons
public class UpdateExpenseDTO {
	
	@NotBlank(message = "Title must not be empty")
	private String title;
	
	@Positive(message = "Amount must be greater than 0")
    private double amount;
	
	@NotNull(message = "Expense date is required")
    private LocalDate date;
	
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
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
    
    
}
