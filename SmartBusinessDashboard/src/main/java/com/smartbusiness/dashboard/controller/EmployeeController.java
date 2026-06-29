package com.smartbusiness.dashboard.controller;

import org.springframework.web.bind.annotation.*;
import com.smartbusiness.dashboard.model.Employee;
import com.smartbusiness.dashboard.service.EmployeeService;
import java.util.List;


@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

private final EmployeeService service;

public EmployeeController(EmployeeService service)
{
this.service=service;
}

// Insert Employee
@PostMapping
public Employee addEmployee(
@RequestBody Employee employee)
{
return service.saveEmployee(employee);
}


// Get All Employees
@GetMapping
public List<Employee> getEmployees()
{
return service.getAllEmployees();

}
}