package com.example.demo.services;

import com.example.demo.models.reports;
import com.example.demo.models.adminusers;

import java.util.List;

public interface reportsservice {

    reports saveReport(reports report);

    List<reports> getAllReports();

    reports getReportById(Integer id);

    List<reports> getReportsByType(String reportType);

    List<reports> getReportsByAdmin(adminusers admin);

    List<reports> getReportsByStatus(String status);
}
