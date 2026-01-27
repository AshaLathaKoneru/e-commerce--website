package com.example.demo.services;

import java.util.List;
import com.example.demo.models.adminusers;

public interface adminusersservice {

    // Create or Update admin user
    adminusers saveAdminUser(adminusers adminUser);

    // Get all admin users
    List<adminusers> getAllAdminUsers();

    // Get admin user by ID
    adminusers getAdminUserById(Integer id);

    // Delete admin user
    void deleteAdminUser(Integer id);
}
