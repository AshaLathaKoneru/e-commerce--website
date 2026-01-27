package com.example.demo.services;

import java.util.List;
import com.example.demo.models.adminpermissions;
import com.example.demo.models.adminroles;

import jakarta.validation.Valid;

public interface adminpermissionsservice {

    // Create or Update admin permission
    adminpermissions saveAdminPermission(adminpermissions adminPermission);

    // Get all admin permissions
    List<adminpermissions> getAllAdminPermissions();

    // Get admin permission by ID
    adminpermissions getAdminPermissionById(Integer id);

    // Delete admin permission
    void deleteAdminPermission(Integer id);

	static adminroles saveAdminRole(@Valid adminroles adminRole) {
		// TODO Auto-generated method stub
		return null;
	}
}
