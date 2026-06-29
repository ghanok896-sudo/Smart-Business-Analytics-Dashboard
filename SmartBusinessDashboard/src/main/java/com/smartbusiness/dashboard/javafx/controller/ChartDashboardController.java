package com.smartbusiness.dashboard.javafx.controller;

import javafx.fxml.FXML;
import javafx.scene.chart.*;

import javafx.scene.control.ScrollPane;

public class ChartDashboardController {
	@FXML
	private PieChart departmentChart;
	@FXML
	private PieChart productCategoryChart;
	@FXML
	private BarChart<String, Number> revenueChart;
	@FXML
	private BarChart<String, Number> salesChart;
	@FXML
	private LineChart<String, Number> salesGrowthChart;
	@FXML
	private LineChart<String, Number> customerGrowthChart;

	@FXML
	public void initialize() {
		loadDepartmentPie();
		loadProductPie();
		loadRevenueBar();
		loadSalesBar();
		loadSalesGrowth();
		loadCustomerGrowth();
	}

	private void loadDepartmentPie() {
		departmentChart.getData().add(new PieChart.Data("IT", 40));
		departmentChart.getData().add(new PieChart.Data("HR", 30));
		departmentChart.getData().add(new PieChart.Data("Finance", 30));
	}

	private void loadProductPie() {
		productCategoryChart.getData().add(new PieChart.Data("Mobile", 50));
		productCategoryChart.getData().add(new PieChart.Data("Laptop", 30));
		productCategoryChart.getData().add(new PieChart.Data("Other", 20));
	}

	private void loadRevenueBar() {
		XYChart.Series<String, Number> series = new XYChart.Series<>();
		series.setName("Revenue");
		series.getData().add(new XYChart.Data<>("Jan", 50000));
		series.getData().add(new XYChart.Data<>("Feb", 70000));
		series.getData().add(new XYChart.Data<>("Mar", 90000));
		revenueChart.getData().add(series);
	}

	private void loadSalesBar() {
		XYChart.Series<String, Number> series = new XYChart.Series<>();
		series.setName("Sales");
		series.getData().add(new XYChart.Data<>("Jan", 20));
		series.getData().add(new XYChart.Data<>("Feb", 50));
		series.getData().add(new XYChart.Data<>("Mar", 90));
		salesChart.getData().add(series);
	}

	private void loadSalesGrowth() {
		XYChart.Series<String, Number> series = new XYChart.Series<>();
		series.setName("Sales Growth");
		series.getData().add(new XYChart.Data<>("Jan", 30));
		series.getData().add(new XYChart.Data<>("Feb", 60));
		series.getData().add(new XYChart.Data<>("Mar", 100));
		salesGrowthChart.getData().add(series);
	}

	private void loadCustomerGrowth() {
		XYChart.Series<String, Number> series = new XYChart.Series<>();
		series.setName("Customers");
		series.getData().add(new XYChart.Data<>("Jan", 10));
		series.getData().add(new XYChart.Data<>("Feb", 40));
		series.getData().add(new XYChart.Data<>("Mar", 80));
		customerGrowthChart.getData().add(series);
	}
}