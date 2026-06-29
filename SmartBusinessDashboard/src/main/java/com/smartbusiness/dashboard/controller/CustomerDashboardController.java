package com.smartbusiness.dashboard.controller;

import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.smartbusiness.dashboard.service.CustomerService;
import com.smartbusiness.dashboard.dto.TopCustomerResponse;

@RestController
@RequestMapping("/api/customers/dashboard")
public class CustomerDashboardController {
	private final CustomerService service;

	public CustomerDashboardController(CustomerService service) {
		this.service = service;
	}

	@GetMapping("/total")
	public long total() {
		return service.totalCustomers();
	}

	@GetMapping("/new")
	public long newCustomers() {
		return service.newCustomers();
	}

	@GetMapping("/growth")
	public List<Object[]> growth() {
		return service.growth();
	}

	@GetMapping("/top")
	public List<TopCustomerResponse> top() {
		return service.topCustomers();
	}
}