package com.smartbusiness.dashboard.dto;

public class FinancialSummary {
	private Double revenue;
	private Double expense;
	private Double profit;

	public FinancialSummary(Double revenue, Double expense, Double profit) {
		this.revenue = revenue;
		this.expense = expense;
		this.profit = profit;
	}

	public Double getRevenue() {
		return revenue;
	}

	public Double getExpense() {
		return expense;
	}

	public Double getProfit() {
		return profit;
	}
}