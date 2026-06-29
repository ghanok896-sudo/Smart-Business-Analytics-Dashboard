package com.smartbusiness.dashboard.dto;

public class ExpenseReport {
	private Double totalExpense;

	public ExpenseReport(Double totalExpense) {
		this.totalExpense = totalExpense;
	}

	public Double getTotalExpense() {
		return totalExpense;
	}
}
