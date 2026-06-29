package com.smartbusiness.dashboard.dto;

public class PerformanceResponse {
	private Double averageScore;

	public PerformanceResponse(Double averageScore) {
		this.averageScore = averageScore;
	}

	public Double getAverageScore() {
		return averageScore;
	}

	public void setAverageScore(Double averageScore) {
		this.averageScore = averageScore;
	}
}