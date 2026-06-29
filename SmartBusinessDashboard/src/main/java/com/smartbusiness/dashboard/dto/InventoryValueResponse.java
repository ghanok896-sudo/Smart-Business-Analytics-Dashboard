package com.smartbusiness.dashboard.dto;

public class InventoryValueResponse {
	private Double inventoryValue;

	public InventoryValueResponse(Double inventoryValue) {
		this.inventoryValue = inventoryValue;
	}

	public Double getInventoryValue() {
		return inventoryValue;
	}

	public void setInventoryValue(Double inventoryValue) {
		this.inventoryValue = inventoryValue;
	}
}