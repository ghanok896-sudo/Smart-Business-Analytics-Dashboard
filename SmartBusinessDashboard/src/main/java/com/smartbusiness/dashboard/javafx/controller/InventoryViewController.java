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
 * public class InventoryViewController {
 * 
 * @FXML private Label products;
 * 
 * @FXML private Label stock;
 * 
 * @FXML private Label lowStock;
 * 
 * @FXML private Label outStock;
 * 
 * @FXML private Label value; private final ObjectMapper mapper = new
 * ObjectMapper();
 * 
 * @FXML public void initialize() { try { ApiClientService api = new
 * ApiClientService();
 * 
 * // Total products String productResponse = api.getTotalProducts();
 * products.setText("Total Products : " + productResponse);
 * 
 * // Available stock String stockResponse = api.getAvailableStock();
 * stock.setText("Available Stock : " + stockResponse);
 * 
 * // Low stock JsonNode low = mapper.readTree(api.getLowStock());
 * lowStock.setText("Low Stock Alerts : " + low.size());
 * 
 * // Out of stock JsonNode out = mapper.readTree(api.getOutOfStock());
 * outStock.setText("Out Of Stock : " + out.size());
 * 
 * // Inventory Value FIXED String valueResponse = api.getInventoryValue();
 * System.out.println("INVENTORY VALUE RESPONSE = " + valueResponse); JsonNode
 * valueNode = mapper.readTree(valueResponse); if
 * (valueNode.has("inventoryValue")) { value.setText("Inventory Value : ₹ " +
 * valueNode.get("inventoryValue").asText()); } else {
 * value.setText("Inventory Value : ₹ 0"); } } catch (Exception e) {
 * e.printStackTrace(); } } }
 */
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
 * public class InventoryViewController {
 * 
 * @FXML private Label products;
 * 
 * @FXML private Label stock;
 * 
 * @FXML private Label lowStock;
 * 
 * @FXML private Label outStock;
 * 
 * @FXML private Label value; private final ObjectMapper mapper = new
 * ObjectMapper();
 * 
 * @FXML public void initialize() { try { ApiClientService api = new
 * ApiClientService(); // TOTAL PRODUCTS String productResponse =
 * api.getTotalProducts(); products.setText("Total Products : " +
 * productResponse); // AVAILABLE STOCK String stockResponse =
 * api.getAvailableStock(); stock.setText("Available Stock : " + stockResponse);
 * // LOW STOCK String lowResponse = api.getLowStock(); JsonNode lowArray =
 * mapper.readTree(lowResponse); lowStock.setText("Low Stock Alerts : " +
 * lowArray.size()); // OUT STOCK String outResponse = api.getOutOfStock();
 * JsonNode outArray = mapper.readTree(outResponse);
 * outStock.setText("Out Of Stock : " + outArray.size()); // INVENTORY VALUE FIX
 * loadInventoryValue(api); } catch (Exception e) { e.printStackTrace();
 * products.setText("Total Products : 0"); stock.setText("Available Stock : 0");
 * lowStock.setText("Low Stock Alerts : 0");
 * outStock.setText("Out Of Stock : 0"); value.setText("Inventory Value : ₹ 0");
 * } }
 * 
 * private void loadInventoryValue(ApiClientService api) throws Exception {
 * String response = api.getInventoryValue();
 * System.out.println("Inventory API Response = " + response); JsonNode node =
 * mapper.readTree(response); double amount = 0; if (node.has("inventoryValue"))
 * { amount = node.get("inventoryValue").asDouble(); } else if
 * (node.has("value")) { amount = node.get("value").asDouble(); } else if
 * (node.isNumber()) { amount = node.asDouble(); }
 * value.setText("Inventory Value : ₹ " + amount); } }
 */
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
 * public class InventoryViewController {
 * 
 * @FXML private Label products;
 * 
 * @FXML private Label stock;
 * 
 * @FXML private Label lowStock;
 * 
 * @FXML private Label outStock;
 * 
 * @FXML private Label value; private final ObjectMapper mapper = new
 * ObjectMapper();
 * 
 * @FXML public void initialize() { try { ApiClientService api = new
 * ApiClientService(); // PRODUCTS String productsResponse =
 * api.getTotalProducts(); products.setText("Total Products : " +
 * cleanValue(productsResponse)); // STOCK String stockResponse =
 * api.getAvailableStock(); stock.setText("Available Stock : " +
 * cleanValue(stockResponse)); // LOW STOCK JsonNode low =
 * mapper.readTree(api.getLowStock()); lowStock.setText("Low Stock Alerts : " +
 * low.size()); // OUT STOCK JsonNode out =
 * mapper.readTree(api.getOutOfStock()); outStock.setText("Out Of Stock : " +
 * out.size()); // INVENTORY VALUE String inventoryResponse =
 * api.getInventoryValue(); System.out.println("VALUE RESPONSE = " +
 * inventoryResponse); JsonNode json = mapper.readTree(inventoryResponse);
 * double inventoryValue = 0; if (json.has("inventoryValue")) { inventoryValue =
 * json.get("inventoryValue").asDouble(); } else if (json.has("value")) {
 * inventoryValue = json.get("value").asDouble(); } else if (json.isNumber()) {
 * inventoryValue = json.asDouble(); } value.setText("Inventory Value : ₹ " +
 * inventoryValue); } catch (Exception e) { e.printStackTrace();
 * value.setText("Inventory Value : ₹ 0"); } }
 * 
 * private String cleanValue(String response) { try { JsonNode node =
 * mapper.readTree(response); if (node.isNumber()) { return node.asText(); } if
 * (node.has("value")) { return node.get("value").asText(); } return response; }
 * catch (Exception e) { return response; } } }
 */
package com.smartbusiness.dashboard.javafx.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.smartbusiness.dashboard.javafx.service.ApiClientService;

public class InventoryViewController {
	@FXML
	private Label products;
	@FXML
	private Label stock;
	@FXML
	private Label lowStock;
	@FXML
	private Label outStock;
	@FXML
	private Label value;
	private final ObjectMapper mapper = new ObjectMapper();

	@FXML
	public void initialize() {
		try {
			ApiClientService api = new ApiClientService();
			// TOTAL PRODUCTS
			String productResponse = api.getTotalProducts();
			products.setText("Total Products : " + productResponse);
			// AVAILABLE STOCK
			String stockResponse = api.getAvailableStock();
			stock.setText("Available Stock : " + stockResponse);
			// LOW STOCK
			String lowResponse = api.getLowStock();
			JsonNode lowNode = mapper.readTree(lowResponse);
			lowStock.setText("Low Stock Alerts : " + lowNode.size());
			// OUT OF STOCK
			String outResponse = api.getOutOfStock();
			JsonNode outNode = mapper.readTree(outResponse);
			outStock.setText("Out Of Stock : " + outNode.size());
			// =========================
			// INVENTORY VALUE FIX
			String valueResponse = api.getInventoryValue();
			System.out.println("JAVA FX VALUE RESPONSE = " + valueResponse);
			JsonNode valueNode = mapper.readTree(valueResponse);
			double inventoryValue = valueNode.get("inventoryValue").asDouble();
			value.setText("Inventory Value : ₹ " + inventoryValue);
		} catch (Exception e) {
			e.printStackTrace();
			value.setText("Inventory Value : ₹ 0");
		}
	}
}