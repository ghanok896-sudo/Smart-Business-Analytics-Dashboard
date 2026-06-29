package com.smartbusiness.dashboard.javafx.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.smartbusiness.dashboard.javafx.service.ApiClientService;

public class CustomerViewController {
	@FXML
	private Label totalCustomers;
	@FXML
	private Label newCustomers;
	@FXML
	private Label growth;
	@FXML
	private Label topCustomers;
	private final ObjectMapper mapper = new ObjectMapper();

	@FXML
	public void initialize() {
		try {
			ApiClientService api = new ApiClientService();
			// ================= TOTAL CUSTOMERS =================
			String totalResponse = api.getTotalCustomers();
			System.out.println("TOTAL RESPONSE = " + totalResponse);
			JsonNode totalNode = mapper.readTree(totalResponse);
			if (totalNode.isNumber()) {
				totalCustomers.setText("Total Customers : " + totalNode.asInt());
			} else {
				totalCustomers.setText("Total Customers : 0");
			}
			// ================= NEW CUSTOMERS =================
			String newResponse = api.getNewCustomers();
			System.out.println("NEW RESPONSE = " + newResponse);
			JsonNode newNode = mapper.readTree(newResponse);
			if (newNode.isNumber()) {
				newCustomers.setText("New Customers : " + newNode.asInt());
			} else {
				newCustomers.setText("New Customers : 0");
			}
			// ================= CUSTOMER GROWTH =================
			String growthResponse = api.getCustomerGrowth();
			System.out.println("GROWTH RESPONSE = " + growthResponse);
			JsonNode growthNode = mapper.readTree(growthResponse);
			StringBuilder growthText = new StringBuilder();
			if (growthNode.isArray()) {
				for (JsonNode node : growthNode) {
					growthText.append(node.toString());
					growthText.append("\n");
				}
			} else {
				growthText.append(growthNode.toString());
			}
			growth.setText(growthText.toString());
			// ================= TOP CUSTOMERS =================
			String topResponse = api.getTopCustomers();
			System.out.println("TOP RESPONSE = " + topResponse);
			JsonNode topNode = mapper.readTree(topResponse);
			StringBuilder topText = new StringBuilder();
			if (topNode.isArray()) {
				for (JsonNode customer : topNode) {
					topText.append(customer.get("customerName").asText());
					topText.append(" : ₹ ");
					topText.append(customer.get("purchaseValue").asText());
					topText.append("\n");
				}
			} else {
				topText.append(topNode.toString());
			}
			topCustomers.setText(topText.toString());
		} catch (Exception e) {
			e.printStackTrace();
			totalCustomers.setText("Total Customers : 0");
			newCustomers.setText("New Customers : 0");
			growth.setText("No Data");
			topCustomers.setText("No Data");
		}
	}
}