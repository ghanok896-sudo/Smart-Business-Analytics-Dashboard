/*
 * package com.smartbusiness.dashboard.service;
 * 
 * import org.springframework.stereotype.Service;
 * 
 * import com.smartbusiness.dashboard.repository.ProductRepository; import
 * com.smartbusiness.dashboard.dto.InventoryValueResponse;
 * 
 * @Service public class InventoryDashboardService { private final
 * ProductRepository repository;
 * 
 * public InventoryDashboardService(ProductRepository repository) {
 * this.repository = repository; }
 * 
 * public long totalProducts() { return repository.count(); }
 * 
 * public Integer availableStock() { Integer stock =
 * repository.availableStock(); return stock == null ? 0 : stock; }
 * 
 * public java.util.List<com.smartbusiness.dashboard.model.Product>
 * lowStockAlerts() { return repository.lowStockProducts(); }
 * 
 * public java.util.List<com.smartbusiness.dashboard.model.Product> outOfStock()
 * { return repository.findByQuantity(0); }
 * 
 * public InventoryValueResponse inventoryValue() { Double result =
 * repository.inventoryValue(); if (result == null) { result = 0.0; } return new
 * InventoryValueResponse(result); } }
 */
package com.smartbusiness.dashboard.service;

import org.springframework.stereotype.Service;

import com.smartbusiness.dashboard.repository.ProductRepository;
import com.smartbusiness.dashboard.dto.InventoryValueResponse;

@Service
public class InventoryDashboardService {
	private final ProductRepository repository;

	public InventoryDashboardService(ProductRepository repository) {
		this.repository = repository;
	}

	public long totalProducts() {
		return repository.count();
	}

	public Integer availableStock() {
		Integer stock = repository.availableStock();
		return stock == null ? 0 : stock;
	}

	public java.util.List<com.smartbusiness.dashboard.model.Product> lowStockAlerts() {
		return repository.lowStockProducts();
	}

	public java.util.List<com.smartbusiness.dashboard.model.Product> outOfStock() {
		return repository.findByQuantity(0);
	}

	public InventoryValueResponse inventoryValue() {
		Double value = repository.inventoryValue();
		if (value == null) {
			value = 0.0;
		}
		System.out.println("DATABASE INVENTORY VALUE = " + value);
		return new InventoryValueResponse(value);
	}
}