package com.smartbusiness.dashboard.repository;

import org.springframework.data.jpa.repository.*;

import com.smartbusiness.dashboard.model.Employee;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
	
// Active Employees
	long countByStatus(String status);
	
// Department Distribution
	@Query("select e.department,count(e) " + "from Employee e " + "group by e.department")
	List<Object[]> countEmployeesByDepartment();
	
// New Joiners
	List<Employee> findTop5ByOrderByJoiningDateDesc();
	
// Performance Average
	@Query("select avg(e.performanceScore) from Employee e")
	Double averagePerformance();
}