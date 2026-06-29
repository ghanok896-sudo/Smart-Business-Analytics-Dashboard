package com.smartbusiness.dashboard.dto;

public class MonthlyReport {
	private String month;
	private Double amount;

	public MonthlyReport(String month, Double amount) {
		this.month = month;
		this.amount = amount;
	}

	public String getMonth() {
		return month;
	}

	public Double getAmount() {
		return amount;
	}
}