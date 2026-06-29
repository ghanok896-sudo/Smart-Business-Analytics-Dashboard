package com.smartbusiness.dashboard.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.smartbusiness.dashboard.dto.ReportResponse;
import com.smartbusiness.dashboard.model.Report;
import com.smartbusiness.dashboard.repository.ReportRepository;

@Service
public class ReportService {
	private final ReportRepository repository;

	public ReportService(ReportRepository repository) {
		this.repository = repository;
	}

	public Report save(Report report) {
		return repository.save(report);
	}

	public ReportResponse employeeReport() {
		List<Report> data = repository.findAll().stream().filter(r -> r.getReportType().equalsIgnoreCase("EMPLOYEE"))
				.toList();
		return new ReportResponse("Employee Report", data);
	}

	public ReportResponse salesReport() {
		List<Report> data = repository.findAll().stream().filter(r -> r.getReportType().equalsIgnoreCase("SALES"))
				.toList();
		return new ReportResponse("Sales Report", data);
	}

	public ReportResponse inventoryReport() {
		List<Report> data = repository.findAll().stream().filter(r -> r.getReportType().equalsIgnoreCase("INVENTORY"))
				.toList();
		return new ReportResponse("Inventory Report", data);
	}

	public ReportResponse customerReport() {
		List<Report> data = repository.findAll().stream().filter(r -> r.getReportType().equalsIgnoreCase("CUSTOMER"))
				.toList();
		return new ReportResponse("Customer Report", data);
	}
}