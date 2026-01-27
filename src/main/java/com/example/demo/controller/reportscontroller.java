package com.example.demo.controller;

import com.example.demo.models.reports;
import com.example.demo.models.adminusers;
import com.example.demo.services.reportsservice;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class reportscontroller {

    private final reportsservice reportsService;

    public reportscontroller(reportsservice reportsService) {
        this.reportsService = reportsService;
    }

    // 1️⃣ Create report
    @PostMapping("/create")
    public ResponseEntity<reports> createReport(@RequestBody reports report) {
        return ResponseEntity.ok(
                reportsService.saveReport(report)
        );
    }

    // 2️⃣ Get all reports
    @GetMapping("/all")
    public ResponseEntity<List<reports>> getAllReports() {
        return ResponseEntity.ok(
                reportsService.getAllReports()
        );
    }

    // 3️⃣ Get report by ID
    @GetMapping("/{id}")
    public ResponseEntity<reports> getReportById(@PathVariable Integer id) {
        return ResponseEntity.ok(
                reportsService.getReportById(id)
        );
    }

    // 4️⃣ Get reports by type
    @GetMapping("/type/{reportType}")
    public ResponseEntity<List<reports>> getReportsByType(
            @PathVariable String reportType) {

        return ResponseEntity.ok(
                reportsService.getReportsByType(reportType)
        );
    }

    // 5️⃣ Get reports by admin
    @GetMapping("/admin/{adminId}")
    public ResponseEntity<List<reports>> getReportsByAdmin(
            @PathVariable Integer adminId) {

        adminusers admin = new adminusers();
        admin.setId(adminId);

        return ResponseEntity.ok(
                reportsService.getReportsByAdmin(admin)
        );
    }

    // 6️⃣ Get reports by status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<reports>> getReportsByStatus(
            @PathVariable String status) {

        return ResponseEntity.ok(
                reportsService.getReportsByStatus(status)
        );
    }
}
