package com.example.demo.services;

import java.util.List;
import com.example.demo.models.auditlogs;

public interface auditlogsservice {

    // Create audit log
    auditlogs saveAuditLog(auditlogs auditLog);

    // Get all audit logs
    List<auditlogs> getAllAuditLogs();

    // Get audit log by ID
    auditlogs getAuditLogById(Integer id);

    // Delete audit log
    void deleteAuditLog(Integer id);
}
