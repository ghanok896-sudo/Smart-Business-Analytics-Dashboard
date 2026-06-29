package com.smartbusiness.dashboard.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.smartbusiness.dashboard.model.Sales;

import com.smartbusiness.dashboard.service.SalesService;

@RestController
@RequestMapping("/api/sales")
public class SalesController {
	private final SalesService service;

	public SalesController(SalesService service) {
		this.service = service;
	}

	@PostMapping
	public Sales addSale(@RequestBody Sales sales) {
		return service.saveSale(sales);
	}

	@GetMapping
	public List<Sales> getSales() {
		return service.getAllSales();
	}
}