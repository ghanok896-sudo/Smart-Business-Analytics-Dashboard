package com.smartbusiness.dashboard.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.smartbusiness.dashboard.dto.*;
import com.smartbusiness.dashboard.model.FinancialTransaction;
import com.smartbusiness.dashboard.service.FinancialService;

@RestController
@RequestMapping("/api/financial/dashboard")
public class FinancialController {
	private final FinancialService service;

	public FinancialController(FinancialService service) {
		this.service = service;
	}

	// ADD TRANSACTION
	@PostMapping("/add")
	public FinancialTransaction add(@RequestBody FinancialTransaction transaction) {
		return service.save(transaction);
	}

	// PROFIT LOSS
	@GetMapping("/summary")
	public FinancialSummary summary() {
		return service.summary();
	}

	// REVENUE ANALYSIS
	@GetMapping("/revenue")
	public Double revenue() {
		return service.revenueAnalysis();
	}

	// EXPENSE TRACKING
	@GetMapping("/expense")
	public ExpenseReport expense() {
		return service.expenseTracking();
	}

	// MONTHLY REPORT
	@GetMapping("/monthly")
	public List<MonthlyReport> monthly() {
		return service.monthlyReport();
	}
}