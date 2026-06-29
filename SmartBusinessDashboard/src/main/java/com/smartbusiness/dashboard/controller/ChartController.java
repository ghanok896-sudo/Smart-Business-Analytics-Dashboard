package com.smartbusiness.dashboard.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.smartbusiness.dashboard.dto.ChartResponse;
import com.smartbusiness.dashboard.service.ChartService;

@RestController
@RequestMapping("/api/charts")
public class ChartController {
	private final ChartService service;

	public ChartController(ChartService service) {
		this.service = service;
	}

	@GetMapping("/department")
	public List<ChartResponse> department() {
		return service.departmentDistribution();
	}

	@GetMapping("/category")
	public List<ChartResponse> category() {
		return service.productCategory();
	}

	@GetMapping("/revenue")
	public List<ChartResponse> revenue() {
		return service.monthlyRevenue();
	}

	@GetMapping("/sales")
	public List<ChartResponse> sales() {
		return service.monthlySales();
	}

	@GetMapping("/sales-growth")
	public List<ChartResponse> salesGrowth() {
		return service.salesGrowth();
	}

	@GetMapping("/customer-growth")
	public List<ChartResponse> customerGrowth() {
		return service.customerGrowth();
	}
}
