package com.example.demo.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.models.adminpermissions;
import com.example.demo.services.adminpermissionsservice;

@RestController
@RequestMapping("/api/adminpermissions")
public class adminpermissionscontroller {

    @Autowired
    private adminpermissionsservice adminpermissionsservice;

    // CREATE or UPDATE admin permission
    @PostMapping
    public adminpermissions createAdminPermission(
            @Valid @RequestBody adminpermissions adminPermission) {
        return adminpermissionsservice.saveAdminPermission(adminPermission);
    }

    // GET all admin permissions
    @GetMapping
    public List<adminpermissions> getAllAdminPermissions() {
        return adminpermissionsservice.getAllAdminPermissions();
    }

    // GET admin permission by ID
    @GetMapping("/{id}")
    public adminpermissions getAdminPermissionById(@PathVariable Integer id) {
        return adminpermissionsservice.getAdminPermissionById(id);
    }

    // DELETE admin permission by ID
    @DeleteMapping("/{id}")
    public String deleteAdminPermission(@PathVariable Integer id) {
        adminpermissionsservice.deleteAdminPermission(id);
        return "Admin permission deleted successfully";
    }
}
