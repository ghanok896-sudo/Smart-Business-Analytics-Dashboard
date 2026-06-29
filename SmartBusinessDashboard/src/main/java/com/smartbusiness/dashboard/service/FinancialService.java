package com.smartbusiness.dashboard.service;

import java.time.Month;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.smartbusiness.dashboard.dto.*;
import com.smartbusiness.dashboard.model.FinancialTransaction;
import com.smartbusiness.dashboard.repository.FinancialTransactionRepository;

@Service
public class FinancialService {
	private final FinancialTransactionRepository repository;

	public FinancialService(FinancialTransactionRepository repository) {
		this.repository = repository;
	}
	// INSERT DATA

	public FinancialTransaction save(FinancialTransaction transaction) {
		return repository.save(transaction);
	}
	// PROFIT LOSS SUMMARY

	public FinancialSummary summary() {
		List<FinancialTransaction> list = repository.findAll();
		double revenue = 0;
		double expense = 0;
		for (FinancialTransaction t : list) {
			if (t.getType().equalsIgnoreCase("REVENUE")) {
				revenue += t.getAmount();
			} else if (t.getType().equalsIgnoreCase("EXPENSE")) {
				expense += t.getAmount();
			}
		}
		return new FinancialSummary(revenue, expense, revenue - expense);
	}
	// REVENUE ANALYSIS

	public Double revenueAnalysis() {
		double total = 0;
		for (FinancialTransaction t : repository.findAll()) {
			if (t.getType().equalsIgnoreCase("REVENUE")) {
				total += t.getAmount();
			}
		}
		return total;
	}
	// EXPENSE TRACKING

	public ExpenseReport expenseTracking() {
		double expense = 0;
		for (FinancialTransaction t : repository.findAll()) {
			if (t.getType().equalsIgnoreCase("EXPENSE")) {
				expense += t.getAmount();
			}
		}
		return new ExpenseReport(expense);
	}
	// MONTHLY REPORT FIXED

	public List<MonthlyReport> monthlyReport() {
		List<MonthlyReport> result = new ArrayList<>();
		List<FinancialTransaction> transactions = repository.findAll();
		for (Month month : Month.values()) {
			double total = 0;
			for (FinancialTransaction t : transactions) {
				if (t.getDate().getMonth().equals(month)) {
					total += t.getAmount();
				}
			}
			// only add months having data
			if (total > 0) {
				result.add(new MonthlyReport(month.name(), total));
			}
		}
		return result;
	}
}