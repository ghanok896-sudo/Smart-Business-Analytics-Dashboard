package com.smartbusiness.dashboard.service;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

import com.smartbusiness.dashboard.repository.SalesRepository;
import com.smartbusiness.dashboard.dto.*;

@Service
public class SalesDashboardService {
	private final SalesRepository repository;

	public SalesDashboardService(SalesRepository repository) {
		this.repository = repository;
	}

	public Double dailySales(LocalDate date) {
		Double value = repository.dailySales(date);
		return value == null ? 0 : value;
	}

	public MonthlyRevenueResponse monthlyRevenue(int month) {
		Double value = repository.monthlyRevenue(month);
		return new MonthlyRevenueResponse(value == null ? 0 : value);
	}

	public QuarterlyRevenueResponse quarterlyRevenue(int quarter) {
		int start = ((quarter - 1) * 3) + 1;
		int end = start + 2;
		Double value = repository.quarterlyRevenue(start, end);
		return new QuarterlyRevenueResponse(value == null ? 0 : value);
	}

	public List<SalesTrendResponse> salesTrend() {
		List<Object[]> rows = repository.salesTrend();
		List<SalesTrendResponse> list = new ArrayList<>();
		for (Object[] r : rows) {
			list.add(new SalesTrendResponse((java.time.LocalDate) r[0], ((Number) r[1]).doubleValue()));
		}
		return list;
	}

	public List<TopProductResponse> topProducts() {
		List<Object[]> rows = repository.topProducts();
		List<TopProductResponse> list = new ArrayList<>();
		for (Object[] r : rows) {
			list.add(new TopProductResponse(((Number) r[0]).longValue(), ((Number) r[1]).longValue()));
		}
		return list;
	}
}