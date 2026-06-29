package com.smartbusiness.dashboard.javafx.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.Node;

import javafx.stage.Stage;

public class DashboardViewController {
	private void openPage(String fileName, String title) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/" + fileName));
			Parent root = loader.load();
			Stage stage = new Stage();
			stage.setTitle(title);
			stage.setScene(new Scene(root, 900, 600));
			stage.show();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@FXML
	public void openEmployee(ActionEvent event) {
		openPage("employee.fxml", "Employee Dashboard");
	}

	@FXML
	public void openInventory(ActionEvent event) {
		openPage("inventory.fxml", "Inventory Dashboard");
	}

	@FXML
	public void openSales(ActionEvent event) {
		openPage("sales.fxml", "Sales Dashboard");
	}

	@FXML
	public void openCustomer(ActionEvent event) {
		openPage("customer.fxml", "Customer Dashboard");
	}

	@FXML
	public void openFinancialDashboard(ActionEvent event) {
		openPage("financial_dashboard.fxml", "Financial Dashboard");
	}

	@FXML
	public void openReports(ActionEvent event) {
		openPage("reports.fxml", "Reports");
	}

	@FXML
	public void openCharts(ActionEvent event) {
		openPage("chart_dashboard.fxml", "Charts Dashboard");
	}

	@FXML
	public void logout(ActionEvent event) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
			Parent root = loader.load();
			Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
			stage.setScene(new Scene(root, 900, 600));
			stage.setTitle("Login");
			stage.show();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}