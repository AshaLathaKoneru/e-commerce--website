package com.example.demo.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.models.auditlogs;
import com.example.demo.services.auditlogsservice;

@RestController
@RequestMapping("/api/auditlogs")
public class auditlogscontroller {

    @Autowired
    private auditlogsservice auditlogsservice;

    // CREATE audit log
    @PostMapping
    public auditlogs createAuditLog(
            @Valid @RequestBody auditlogs auditLog) {
        return auditlogsservice.saveAuditLog(auditLog);
    }

    // GET all audit logs
    @GetMapping
    public List<auditlogs> getAllAuditLogs() {
        return auditlogsservice.getAllAuditLogs();
    }

    // GET audit log by ID
    @GetMapping("/{id}")
    public auditlogs getAuditLogById(@PathVariable Integer id) {
        return auditlogsservice.getAuditLogById(id);
    }

    // DELETE audit log
    @DeleteMapping("/{id}")
    public String deleteAuditLog(@PathVariable Integer id) {
        auditlogsservice.deleteAuditLog(id);
        return "Audit log deleted successfully";
    }
}
