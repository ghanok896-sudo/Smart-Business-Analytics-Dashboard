package com.smartbusiness.dashboard.dto;

import lombok.Data;

@Data
public class QuarterlyRevenueResponse {

private Double revenue;

public QuarterlyRevenueResponse(Double revenue)
{
this.revenue=revenue;
}

public Double getRevenue() {
	return revenue;
}

public void setRevenue(Double revenue) {
	this.revenue = revenue;
}

}
