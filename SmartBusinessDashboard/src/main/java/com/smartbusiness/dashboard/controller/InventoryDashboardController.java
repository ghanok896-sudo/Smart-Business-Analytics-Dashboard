/*
 * package com.smartbusiness.dashboard.controller;
 * 
 * import org.springframework.web.bind.annotation.*; import java.util.List;
 * import com.smartbusiness.dashboard.service.InventoryDashboardService; import
 * com.smartbusiness.dashboard.model.Product; import
 * com.smartbusiness.dashboard.dto.InventoryValueResponse;
 * 
 * @RestController
 * 
 * @RequestMapping("/api/inventory/dashboard") public class
 * InventoryDashboardController { private final InventoryDashboardService
 * service;
 * 
 * public InventoryDashboardController(InventoryDashboardService service) {
 * this.service = service; }
 * 
 * // Total Products
 * 
 * @GetMapping("/total") public long totalProducts() { return
 * service.totalProducts(); }
 * 
 * // Available Stock
 * 
 * @GetMapping("/stock") public Integer availableStock() { return
 * service.availableStock(); }
 * 
 * // Low Stock Alerts
 * 
 * @GetMapping("/low-stock") public List<Product> lowStock() { return
 * service.lowStockAlerts(); }
 * 
 * // Out Of Stock
 * 
 * @GetMapping("/out-stock") public List<Product> outStock() { return
 * service.outOfStock(); }
 * 
 * // Inventory Value
 * 
 * @GetMapping("/value") public InventoryValueResponse value() { return
 * service.inventoryValue(); } }
 */
package com.smartbusiness.dashboard.controller;

import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.smartbusiness.dashboard.service.InventoryDashboardService;
import com.smartbusiness.dashboard.model.Product;
import com.smartbusiness.dashboard.dto.InventoryValueResponse;

@RestController
@RequestMapping("/api/inventory/dashboard")
public class InventoryDashboardController {
	private final InventoryDashboardService service;

	public InventoryDashboardController(InventoryDashboardService service) {
		this.service = service;
	}

	@GetMapping("/value")
	public InventoryValueResponse value() {
		return service.inventoryValue();
	}

	@GetMapping("/total")
	public long totalProducts() {
		return service.totalProducts();
	}

	@GetMapping("/stock")
	public Integer stock() {
		return service.availableStock();
	}

	@GetMapping("/low-stock")
	public List<Product> lowStock() {
		return service.lowStockAlerts();
	}

	@GetMapping("/out-stock")
	public List<Product> outStock() {
		return service.outOfStock();
	}
}