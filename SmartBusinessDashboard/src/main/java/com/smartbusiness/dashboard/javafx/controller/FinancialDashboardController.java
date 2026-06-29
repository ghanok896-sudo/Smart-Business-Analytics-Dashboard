package com.smartbusiness.dashboard.javafx.controller;

import javafx.fxml.FXML;
import javafx.scene.chart.*;

import javafx.scene.control.Label;

import org.springframework.stereotype.Controller;

import com.fasterxml.jackson.databind.*;

import java.net.http.*;
import java.net.*;

@Controller
public class FinancialDashboardController {
	@FXML
	private Label revenueLabel;
	@FXML
	private Label expenseLabel;
	@FXML
	private Label profitLabel;
	@FXML
	private BarChart<String, Number> monthlyChart;
	private final String BASE_URL = "http://localhost:8080/api/financial/dashboard";

	@FXML
	public void initialize() {
		loadSummary();
		loadMonthly();
	}

	private void loadSummary() {
		try {
			HttpClient client = HttpClient.newHttpClient();
			HttpRequest request = HttpRequest.newBuilder().uri(URI.create(BASE_URL + "/summary")).GET().build();
			HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
			ObjectMapper mapper = new ObjectMapper();
			JsonNode json = mapper.readTree(response.body());
			revenueLabel.setText(json.get("revenue").asText());
			expenseLabel.setText(json.get("expense").asText());
			profitLabel.setText(json.get("profit").asText());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void loadMonthly() {
		try {
			HttpClient client = HttpClient.newHttpClient();
			HttpRequest request = HttpRequest.newBuilder().uri(URI.create(BASE_URL + "/monthly")).GET().build();
			HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
			ObjectMapper mapper = new ObjectMapper();
			JsonNode array = mapper.readTree(response.body());
			XYChart.Series<String, Number> series = new XYChart.Series<>();
			for (JsonNode node : array) {
				series.getData().add(new XYChart.Data<>(node.get("month").asText(), node.get("amount").asDouble()));
			}
			monthlyChart.getData().add(series);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}