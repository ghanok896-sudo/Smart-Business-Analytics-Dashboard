package com.smartbusiness.dashboard.javafx.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiClientService {
	private final String BASE_URL = "http://localhost:8080";
	private final HttpClient client = HttpClient.newHttpClient();

	private String get(String url) throws Exception {
		HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).GET().build();
		HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
		System.out.println("API URL : " + url);
		System.out.println("API RESPONSE : " + response.body());
		return response.body();
	}
// ================= EMPLOYEE DASHBOARD =================

	public String getTotalEmployees() throws Exception {
		return get(BASE_URL + "/api/employees/dashboard/total");
	}

	public String getActiveEmployees() throws Exception {
		return get(BASE_URL + "/api/employees/dashboard/active");
	}

	public String getDepartment() throws Exception {
		return get(BASE_URL + "/api/employees/dashboard/department");
	}

	public String getNewJoiners() throws Exception {
		return get(BASE_URL + "/api/employees/dashboard/new-joiners");
	}

	public String getPerformance() throws Exception {
		return get(BASE_URL + "/api/employees/dashboard/performance");
	}
	// ================= INVENTORY DASHBOARD =================
	// ================= INVENTORY =================

	public String getTotalProducts() throws Exception {
		return get(BASE_URL + "/api/inventory/dashboard/total");
	}

	public String getAvailableStock() throws Exception {
		return get(BASE_URL + "/api/inventory/dashboard/stock");
	}

	public String getLowStock() throws Exception {
		return get(BASE_URL + "/api/inventory/dashboard/low-stock");
	}

	public String getOutOfStock() throws Exception {
		return get(BASE_URL + "/api/inventory/dashboard/out-stock");
	}

	public String getInventoryValue() throws Exception {
		return get(BASE_URL + "/api/inventory/dashboard/value");
	}
// ================= SALES DASHBOARD =================

	public String getDailySales() throws Exception {
		return get(BASE_URL + "/api/sales/dashboard/daily");
	}

	public String getMonthlyRevenue() throws Exception {
		return get(BASE_URL + "/api/sales/dashboard/monthly");
	}

	public String getQuarterlyRevenue() throws Exception {
		return get(BASE_URL + "/api/sales/dashboard/quarterly");
	}

	public String getSalesTrends() throws Exception {
		return get(BASE_URL + "/api/sales/dashboard/trend");
	}

	public String getTopProducts() throws Exception {
		return get(BASE_URL + "/api/sales/dashboard/top-products");
	}
	// ================= CUSTOMER DASHBOARD =================

	public String getTotalCustomers() throws Exception {
		return get(BASE_URL + "/api/customers/dashboard/total");
	}

	public String getNewCustomers() throws Exception {
		return get(BASE_URL + "/api/customers/dashboard/new");
	}

	public String getCustomerGrowth() throws Exception {
		return get(BASE_URL + "/api/customers/dashboard/growth");
	}

	public String getTopCustomers() throws Exception {
		return get(BASE_URL + "/api/customers/dashboard/top");
	}

	public String getFinancialSummary() throws Exception {
		return get(BASE_URL + "/api/financial/dashboard/summary");
	}
}