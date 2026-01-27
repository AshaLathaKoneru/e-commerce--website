package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.reports;
import com.example.demo.models.adminusers;

import java.util.List;

@Repository
public interface reportsrepository extends JpaRepository<reports, Integer> {

    List<reports> findByReportType(String reportType);

    List<reports> findByGeneratedBy(adminusers admin);

    List<reports> findByStatus(String status);
}
