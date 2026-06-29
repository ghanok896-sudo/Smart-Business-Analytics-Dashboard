package com.smartbusiness.dashboard.controller;

import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.smartbusiness.dashboard.service.EmployeeDashboardService;

import com.smartbusiness.dashboard.dto.*;

import com.smartbusiness.dashboard.model.Employee;

@RestController
@RequestMapping("/api/employees/dashboard")
public class EmployeeDashboardController {
	private final EmployeeDashboardService service;

	public EmployeeDashboardController(EmployeeDashboardService service) {
		this.service = service;
	}
	
// Total Employees
	@GetMapping("/total")
	public long total() {
		return service.totalEmployees();
	}
	
// Active Employees
	@GetMapping("/active")
	public long active() {
		return service.activeEmployees();
	}
	
// Department Distribution
	@GetMapping("/department")
	public List<DepartmentCountResponse> department() {
		return service.departmentDistribution();
	}
	
// New Joiners
	@GetMapping("/new-joiners")
	public List<Employee> joiners() {
		return service.newJoiners();
	}
	
// Performance
	@GetMapping("/performance")
	public PerformanceResponse performance() {
		return service.performance();
	}
}