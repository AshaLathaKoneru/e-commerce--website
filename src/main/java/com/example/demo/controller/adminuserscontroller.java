package com.example.demo.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.models.adminusers;
import com.example.demo.services.adminusersservice;

@RestController
@RequestMapping("/api/adminusers")
public class adminuserscontroller {

    @Autowired
    private adminusersservice adminusersservice;

    // CREATE or UPDATE admin user
    @PostMapping
    public adminusers createAdminUser(
            @Valid @RequestBody adminusers adminUser) {
        return adminusersservice.saveAdminUser(adminUser);
    }

    // GET all admin users
    @GetMapping
    public List<adminusers> getAllAdminUsers() {
        return adminusersservice.getAllAdminUsers();
    }

    // GET admin user by ID
    @GetMapping("/{id}")
    public adminusers getAdminUserById(@PathVariable Integer id) {
        return adminusersservice.getAdminUserById(id);
    }

    // DELETE admin user
    @DeleteMapping("/{id}")
    public String deleteAdminUser(@PathVariable Integer id) {
        adminusersservice.deleteAdminUser(id);
        return "Admin user deleted successfully";
    }
}
