package com.smartbusiness.dashboard.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.smartbusiness.dashboard.model.Sales;
import com.smartbusiness.dashboard.repository.SalesRepository;

@Service
public class SalesService {
	private final SalesRepository repository;

	public SalesService(SalesRepository repository) {
		this.repository = repository;
	}

	public Sales saveSale(Sales sales) {
		return repository.save(sales);
	}

	public List<Sales> getAllSales() {
		return repository.findAll();
	}
}