package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.models.adminpermissions;

public interface adminpermission 
        extends JpaRepository<adminpermissions, Integer> {

    // Custom finder (optional)
    adminpermissions findByPermissionName(String permissionName);
}

