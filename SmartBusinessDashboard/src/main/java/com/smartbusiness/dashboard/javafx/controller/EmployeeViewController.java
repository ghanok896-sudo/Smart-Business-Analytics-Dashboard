package com.smartbusiness.dashboard.javafx.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.smartbusiness.dashboard.javafx.service.ApiClientService;

public class EmployeeViewController {
	@FXML
	private Label totalEmployees;
	@FXML
	private Label activeEmployees;
	@FXML
	private Label departmentChart;
	@FXML
	private Label newJoiners;
	@FXML
	private Label performance;
	private ObjectMapper mapper = new ObjectMapper();

	@FXML
	public void initialize() {
		try {
			ApiClientService api = new ApiClientService();
			
			// TOTAL
			String total = api.getTotalEmployees();
			totalEmployees.setText(total);
			
			// ACTIVE
			String active = api.getActiveEmployees();
			activeEmployees.setText(active);
			
			// DEPARTMENT
			String deptResponse = api.getDepartment();
			JsonNode deptArray = mapper.readTree(deptResponse);
			StringBuilder deptText = new StringBuilder();
			for (JsonNode d : deptArray) {
				deptText.append(d.get("department").asText()).append(" : ").append(d.get("count").asInt()).append("\n");
			}
			departmentChart.setText(deptText.toString());
			
			// NEW JOINERS
			String joinResponse = api.getNewJoiners();
			JsonNode joinArray = mapper.readTree(joinResponse);
			StringBuilder joinText = new StringBuilder();
			for (JsonNode e : joinArray) {
				joinText.append(e.get("employeeName").asText()).append(" - ").append(e.get("department").asText())
						.append("\n");
			}
			newJoiners.setText(joinText.toString());
			
			// PERFORMANCE
			String perfResponse = api.getPerformance();
			JsonNode perf = mapper.readTree(perfResponse);
			if (perf.has("averageScore")) {
				performance.setText("Average : " + perf.get("averageScore").asText());
			} else {
				performance.setText("Average : 0");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}