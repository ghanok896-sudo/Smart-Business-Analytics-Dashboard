package com.smartbusiness.dashboard.controller;

import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.smartbusiness.dashboard.model.Customer;
import com.smartbusiness.dashboard.repository.CustomerRepository;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
	private final CustomerRepository repository;

	public CustomerController(CustomerRepository repository) {
		this.repository = repository;
	}

	// CREATE CUSTOMER
	@PostMapping
	public Customer createCustomer(@RequestBody Customer customer) {
		return repository.save(customer);
	}

	// GET ALL CUSTOMERS
	@GetMapping
	public List<Customer> getAllCustomers() {
		return repository.findAll();
	}

	// GET BY ID
	@GetMapping("/{id}")
	public Customer getCustomer(@PathVariable Long id) {
		return repository.findById(id).orElse(null);
	}

	// DELETE
	@DeleteMapping("/{id}")
	public String deleteCustomer(@PathVariable Long id) {
		repository.deleteById(id);
		return "Deleted";
	}
}