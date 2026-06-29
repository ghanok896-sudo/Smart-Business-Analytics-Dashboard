/*
 * package com.smartbusiness.dashboard.javafx.controller;
 * 
 * import javafx.fxml.FXML; import javafx.scene.control.Label;
 * 
 * import com.fasterxml.jackson.databind.JsonNode; import
 * com.fasterxml.jackson.databind.ObjectMapper;
 * 
 * import com.smartbusiness.dashboard.javafx.service.ApiClientService;
 * 
 * public class SalesViewController {
 * 
 * @FXML private Label dailySales;
 * 
 * @FXML private Label monthlyRevenue;
 * 
 * @FXML private Label quarterlyRevenue;
 * 
 * @FXML private Label salesTrends;
 * 
 * @FXML private Label topProducts; private ObjectMapper mapper = new
 * ObjectMapper();
 * 
 * @FXML public void initialize() { try { ApiClientService api = new
 * ApiClientService(); loadDaily(api); loadMonthly(api); loadQuarterly(api);
 * loadTrend(api); loadProducts(api); } catch (Exception e) {
 * e.printStackTrace(); } }
 * 
 * private void loadDaily(ApiClientService api) throws Exception { String
 * response = api.getDailySales(); System.out.println("DAILY = " + response);
 * JsonNode node = mapper.readTree(response); if (node.isNumber()) {
 * dailySales.setText("₹ " + node.asDouble()); } else {
 * dailySales.setText("₹ 0"); } }
 * 
 * private void loadMonthly(ApiClientService api) throws Exception { String
 * response = api.getMonthlyRevenue(); System.out.println("MONTHLY = " +
 * response); JsonNode node = mapper.readTree(response);
 * monthlyRevenue.setText("₹ " + node.get("revenue").asDouble()); }
 * 
 * private void loadQuarterly(ApiClientService api) throws Exception { String
 * response = api.getQuarterlyRevenue(); System.out.println("QUARTER = " +
 * response); JsonNode node = mapper.readTree(response);
 * quarterlyRevenue.setText("₹ " + node.get("revenue").asDouble()); }
 * 
 * private void loadTrend(ApiClientService api) throws Exception { String
 * response = api.getSalesTrends(); System.out.println("TREND = " + response);
 * salesTrends.setText(response); }
 * 
 * private void loadProducts(ApiClientService api) throws Exception { String
 * response = api.getTopProducts(); System.out.println("PRODUCT = " + response);
 * topProducts.setText(response); } }
 */
package com.smartbusiness.dashboard.javafx.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.smartbusiness.dashboard.javafx.service.ApiClientService;

public class SalesViewController {
	@FXML
	private Label dailySales;
	@FXML
	private Label monthlyRevenue;
	@FXML
	private Label quarterlyRevenue;
	@FXML
	private Label salesTrends;
	@FXML
	private Label topProducts;
	private final ObjectMapper mapper = new ObjectMapper();

	@FXML
	public void initialize() {
		try {
			ApiClientService api = new ApiClientService();
			loadDaily(api);
			loadMonthly(api);
			loadQuarterly(api);
			loadTrend(api);
			loadProducts(api);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void loadDaily(ApiClientService api) throws Exception {
		String response = api.getDailySales();
		dailySales.setText("₹ " + response);
	}

	private void loadMonthly(ApiClientService api) throws Exception {
		JsonNode node = mapper.readTree(api.getMonthlyRevenue());
		monthlyRevenue.setText("₹ " + node.get("revenue").asText());
	}

	private void loadQuarterly(ApiClientService api) throws Exception {
		JsonNode node = mapper.readTree(api.getQuarterlyRevenue());
		quarterlyRevenue.setText("₹ " + node.get("revenue").asText());
	}

	private void loadTrend(ApiClientService api) throws Exception {
		String response = api.getSalesTrends();
		JsonNode array = mapper.readTree(response);
		StringBuilder sb = new StringBuilder();
		for (JsonNode item : array) {
			String date = item.get("date").asText();
			String amount = item.get("amount").asText();
			sb.append(date).append(" : ₹ ").append(amount).append("\n");
		}
		salesTrends.setText(sb.toString());
	}

	private void loadProducts(ApiClientService api) throws Exception {
		String response = api.getTopProducts();
		JsonNode array = mapper.readTree(response);
		StringBuilder sb = new StringBuilder();
		for (JsonNode item : array) {
			String productId = item.get("productId").asText();
			String quantity = item.get("quantity").asText();
			sb.append("Product ").append(productId).append(" : Quantity ").append(quantity).append("\n");
		}
		topProducts.setText(sb.toString());
	}
}
