package com.smartbusiness.dashboard.dto;

import lombok.Data;

@Data
public class MonthlyRevenueResponse {

private Double revenue;
public MonthlyRevenueResponse(Double revenue)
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