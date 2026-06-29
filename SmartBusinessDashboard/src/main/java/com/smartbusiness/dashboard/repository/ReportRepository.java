package com.smartbusiness.dashboard.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartbusiness.dashboard.model.Report;

public interface ReportRepository extends JpaRepository<Report, Long> {
}