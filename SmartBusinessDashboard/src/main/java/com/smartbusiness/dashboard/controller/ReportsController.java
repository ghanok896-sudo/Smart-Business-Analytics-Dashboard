/*
 * package com.smartbusiness.dashboard.controller;
 * 
 * import java.util.List;
 * 
 * import org.springframework.web.bind.annotation.*;
 * 
 * import com.smartbusiness.dashboard.model.Employee; import
 * com.smartbusiness.dashboard.model.Customer; import
 * com.smartbusiness.dashboard.model.Product; import
 * com.smartbusiness.dashboard.model.Sales;
 * 
 * import com.smartbusiness.dashboard.repository.EmployeeRepository; import
 * com.smartbusiness.dashboard.repository.CustomerRepository; import
 * com.smartbusiness.dashboard.repository.ProductRepository; import
 * com.smartbusiness.dashboard.repository.SalesRepository;
 * 
 * @RestController
 * 
 * @RequestMapping("/api/reports") public class ReportsController { private
 * final EmployeeRepository employeeRepository; private final CustomerRepository
 * customerRepository; private final ProductRepository productRepository;
 * private final SalesRepository salesRepository;
 * 
 * public ReportsController(EmployeeRepository employeeRepository,
 * CustomerRepository customerRepository, ProductRepository productRepository,
 * SalesRepository salesRepository) { this.employeeRepository =
 * employeeRepository; this.customerRepository = customerRepository;
 * this.productRepository = productRepository; this.salesRepository =
 * salesRepository; }
 * 
 * @GetMapping("/employee") public List<Employee> employee() { return
 * employeeRepository.findAll(); }
 * 
 * @GetMapping("/customer") public List<Customer> customer() { return
 * customerRepository.findAll(); }
 * 
 * @GetMapping("/inventory") public List<Product> inventory() { return
 * productRepository.findAll(); }
 * 
 * @GetMapping("/sales") public List<Sales> sales() { return
 * salesRepository.findAll(); } }
 */
/*
 * package com.smartbusiness.dashboard.controller;
 * 
 * import java.util.List;
 * 
 * import org.springframework.web.bind.annotation.*;
 * 
 * import com.smartbusiness.dashboard.model.Employee; import
 * com.smartbusiness.dashboard.model.Customer; import
 * com.smartbusiness.dashboard.model.Product; import
 * com.smartbusiness.dashboard.model.Sales;
 * 
 * import com.smartbusiness.dashboard.repository.EmployeeRepository; import
 * com.smartbusiness.dashboard.repository.CustomerRepository; import
 * com.smartbusiness.dashboard.repository.ProductRepository; import
 * com.smartbusiness.dashboard.repository.SalesRepository;
 * 
 * @RestController
 * 
 * @RequestMapping("/api/reports") public class ReportsController { private
 * final EmployeeRepository employeeRepository; private final CustomerRepository
 * customerRepository; private final ProductRepository productRepository;
 * private final SalesRepository salesRepository;
 * 
 * public ReportsController(EmployeeRepository employeeRepository,
 * CustomerRepository customerRepository, ProductRepository productRepository,
 * SalesRepository salesRepository) { this.employeeRepository =
 * employeeRepository; this.customerRepository = customerRepository;
 * this.productRepository = productRepository; this.salesRepository =
 * salesRepository; }
 * 
 * @GetMapping("/employee") public List<Employee> employeeReport() { return
 * employeeRepository.findAll(); }
 * 
 * @GetMapping("/customer") public List<Customer> customerReport() { return
 * customerRepository.findAll(); }
 * 
 * @GetMapping("/inventory") public List<Product> inventoryReport() { return
 * productRepository.findAll(); }
 * 
 * @GetMapping("/sales") public List<Sales> salesReport() { return
 * salesRepository.findAll(); } }
 */
package com.smartbusiness.dashboard.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.smartbusiness.dashboard.model.Employee;
import com.smartbusiness.dashboard.model.Customer;
import com.smartbusiness.dashboard.model.Product;
import com.smartbusiness.dashboard.model.Sales;

import com.smartbusiness.dashboard.repository.EmployeeRepository;
import com.smartbusiness.dashboard.repository.CustomerRepository;
import com.smartbusiness.dashboard.repository.ProductRepository;
import com.smartbusiness.dashboard.repository.SalesRepository;

@RestController
@RequestMapping("/api/reports")
public class ReportsController {
	private final EmployeeRepository employeeRepository;
	private final CustomerRepository customerRepository;
	private final ProductRepository productRepository;
	private final SalesRepository salesRepository;

	public ReportsController(EmployeeRepository employeeRepository, CustomerRepository customerRepository,
			ProductRepository productRepository, SalesRepository salesRepository) {
		this.employeeRepository = employeeRepository;
		this.customerRepository = customerRepository;
		this.productRepository = productRepository;
		this.salesRepository = salesRepository;
	}

	@GetMapping("/employee")
	public List<Employee> employee() {
		return employeeRepository.findAll();
	}

	@GetMapping("/customer")
	public List<Customer> customer() {
		return customerRepository.findAll();
	}

	@GetMapping("/inventory")
	public List<Product> inventory() {
		return productRepository.findAll();
	}

	@GetMapping("/sales")
	public List<Sales> sales() {
		return salesRepository.findAll();
	}
}