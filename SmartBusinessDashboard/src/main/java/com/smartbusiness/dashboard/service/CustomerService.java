/*
 * package com.smartbusiness.dashboard.service;
 * 
 * import org.springframework.stereotype.Service;
 * 
 * import com.smartbusiness.dashboard.repository.CustomerRepository; import
 * com.smartbusiness.dashboard.dto.TopCustomerResponse;
 * 
 * import java.time.LocalDate; import java.util.*;
 * 
 * @Service public class CustomerService { private final CustomerRepository
 * repository;
 * 
 * public CustomerService(CustomerRepository repository) { this.repository =
 * repository; } // Total Customers
 * 
 * public long totalCustomers() { return repository.count(); } // New Customers
 * 
 * public long newCustomers() { return
 * repository.newCustomers(LocalDate.now().minusDays(30)); } // Growth
 * 
 * public List<Object[]> growth() { return repository.growth(); } // Top
 * Customers
 * 
 * public List<TopCustomerResponse> topCustomers() { List<TopCustomerResponse>
 * list = new ArrayList<>(); repository.findAll().stream().limit(5).forEach(c ->
 * { list.add(new TopCustomerResponse(c.getCustomerName(), 0.0)); }); return
 * list; } }
 */
package com.smartbusiness.dashboard.service;

import org.springframework.stereotype.Service;

import com.smartbusiness.dashboard.repository.CustomerRepository;
import com.smartbusiness.dashboard.dto.TopCustomerResponse;

import java.time.LocalDate;
import java.util.*;

import com.smartbusiness.dashboard.model.Customer;

@Service
public class CustomerService {
	private final CustomerRepository repository;

	public CustomerService(CustomerRepository repository) {
		this.repository = repository;
	}
// Total Customers

	public long totalCustomers() {
		return repository.count();
	}
// New Customers

	public long newCustomers() {
		return repository.newCustomers(LocalDate.now().minusDays(30));
	}
// Growth

	public List<Object[]> growth() {
		return repository.growth();
	}
// Top Customers

	public List<TopCustomerResponse> topCustomers() {
		List<TopCustomerResponse> result = new ArrayList<>();
		List<Customer> customers = repository.findTop5ByOrderByPurchaseValueDesc();
		for (Customer c : customers) {
			result.add(new TopCustomerResponse(c.getCustomerName(), c.getPurchaseValue()));
		}
		return result;
	}
}