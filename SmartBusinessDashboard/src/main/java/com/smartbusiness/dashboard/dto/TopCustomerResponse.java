package com.smartbusiness.dashboard.dto;

public class TopCustomerResponse {
	private String customerName;
	private Double purchaseValue;

	public TopCustomerResponse(String customerName, Double purchaseValue) {
		this.customerName = customerName;
		this.purchaseValue = purchaseValue;
	}

	public String getCustomerName() {
		return customerName;
	}

	public Double getPurchaseValue() {
		return purchaseValue;
	}
}