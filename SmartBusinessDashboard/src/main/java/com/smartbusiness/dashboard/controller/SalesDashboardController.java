package com.smartbusiness.dashboard.controller;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

import com.smartbusiness.dashboard.service.SalesDashboardService;
import com.smartbusiness.dashboard.dto.*;

@RestController
@RequestMapping("/api/sales/dashboard")
public class SalesDashboardController {
	private final SalesDashboardService service;

	public SalesDashboardController(SalesDashboardService service) {
		this.service = service;
	}

	@GetMapping("/daily")
	public Double daily() {
		return service.dailySales(LocalDate.now());
	}

	@GetMapping("/monthly")
	public MonthlyRevenueResponse monthly() {
		return service.monthlyRevenue(LocalDate.now().getMonthValue());
	}

	@GetMapping("/quarterly")
	public QuarterlyRevenueResponse quarterly() {
		int month = LocalDate.now().getMonthValue();
		int quarter = ((month - 1) / 3) + 1;
		return service.quarterlyRevenue(quarter);
	}

	@GetMapping("/trend")
	public List<SalesTrendResponse> trend() {
		return service.salesTrend();
	}

	@GetMapping("/top-products")
	public List<TopProductResponse> products() {
		return service.topProducts();  
	}
}