package com.smartbusiness.dashboard.service;

import org.springframework.stereotype.Service;

import java.util.*;

import com.smartbusiness.dashboard.repository.EmployeeRepository;

import com.smartbusiness.dashboard.model.Employee;

import com.smartbusiness.dashboard.dto.*;

@Service
public class EmployeeDashboardService {
	private final EmployeeRepository repository;

	public EmployeeDashboardService(EmployeeRepository repository) {
		this.repository = repository;
	}
	
// Total Employees
	public long totalEmployees() {
		return repository.count();
	}
	
// Active Employees
	public long activeEmployees() {
		return repository.countByStatus("ACTIVE");
	}
	
// Department Distribution
	public List<DepartmentCountResponse> departmentDistribution() {
		List<Object[]> data = repository.countEmployeesByDepartment();
		List<DepartmentCountResponse> result = new ArrayList<>();
		for (Object[] row : data) {
			result.add(new DepartmentCountResponse((String) row[0], ((Number) row[1]).longValue()));
		}
		return result;
	}
	
// New Joiners
	public List<Employee> newJoiners() {
		return repository.findTop5ByOrderByJoiningDateDesc();
	}
	
// Performance Summary
	public PerformanceResponse performance() {
		Double avg = repository.averagePerformance();
		if (avg == null) {
			avg = 0.0;
		}
		return new PerformanceResponse(avg);
	}
}