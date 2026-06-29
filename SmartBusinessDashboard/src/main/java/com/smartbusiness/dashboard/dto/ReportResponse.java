package com.smartbusiness.dashboard.dto;

public class ReportResponse {
	private String title;
	private Object data;

	public ReportResponse(String title, Object data) {
		this.title = title;
		this.data = data;
	}

	public String getTitle() {
		return title;
	}

	public Object getData() {
		return data;
	}
}