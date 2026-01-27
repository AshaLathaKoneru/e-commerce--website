package com.example.demo.services;

import java.util.List;
import com.example.demo.models.adminroles;

public interface adminrolesservices {

    // Create or Update admin role
    adminroles saveAdminRole(adminroles adminRole);

    // Get all admin roles
    List<adminroles> getAllAdminRoles();

    // Get admin role by ID
    adminroles getAdminRoleById(Integer id);

    // Delete admin role
    void deleteAdminRole(Integer id);
}
