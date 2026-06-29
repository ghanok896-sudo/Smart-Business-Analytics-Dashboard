package com.smartbusiness.dashboard.service;

import java.util.*;

import org.springframework.stereotype.Service;

import com.smartbusiness.dashboard.dto.ChartResponse;

@Service
public class ChartService {
	/*
	 * Department Pie Chart
	 */
	public List<ChartResponse> departmentDistribution() {
		List<ChartResponse> data = new ArrayList<>();
		data.add(new ChartResponse("IT", 2.0));
		data.add(new ChartResponse("HR", 1.0));
		data.add(new ChartResponse("Finance", 1.0));
		return data;
	}
	/*
	 * Product Category Pie
	 */

	public List<ChartResponse> productCategory() {
		List<ChartResponse> data = new ArrayList<>();
		data.add(new ChartResponse("Mobile", 10.0));
		data.add(new ChartResponse("Laptop", 5.0));
		data.add(new ChartResponse("Accessories", 8.0));
		return data;
	}
	/*
	 * Monthly Revenue Bar
	 */

	public List<ChartResponse> monthlyRevenue() {
		List<ChartResponse> data = new ArrayList<>();
		data.add(new ChartResponse("Jan", 50000.0));
		data.add(new ChartResponse("Feb", 70000.0));
		data.add(new ChartResponse("Mar", 90000.0));
		return data;
	}
	/*
	 * Monthly Sales Bar
	 */

	public List<ChartResponse> monthlySales() {
		List<ChartResponse> data = new ArrayList<>();
		data.add(new ChartResponse("Jan", 50.0));
		data.add(new ChartResponse("Feb", 80.0));
		data.add(new ChartResponse("Mar", 120.0));
		return data;
	}
	/*
	 * Sales Growth Line
	 */

	public List<ChartResponse> salesGrowth() {
		List<ChartResponse> data = new ArrayList<>();
		data.add(new ChartResponse("Jan", 20.0));
		data.add(new ChartResponse("Feb", 50.0));
		data.add(new ChartResponse("Mar", 90.0));
		return data;
	}
	/*
	 * Customer Growth Line
	 */

	public List<ChartResponse> customerGrowth() {
		List<ChartResponse> data = new ArrayList<>();
		data.add(new ChartResponse("Jan", 10.0));
		data.add(new ChartResponse("Feb", 30.0));
		data.add(new ChartResponse("Mar", 70.0));
		return data;
	}
}