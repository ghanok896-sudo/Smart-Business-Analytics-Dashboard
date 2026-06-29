package com.smartbusiness.dashboard.dto;

public class CustomerGrowthResponse {
	private int year;
	private int month;
	private long count;

	public CustomerGrowthResponse(int year, int month, long count) {
		this.year = year;
		this.month = month;
		this.count = count;
	}

	public int getYear() {
		return year;
	}

	public int getMonth() {
		return month;
	}

	public long getCount() {
		return count;
	}
}