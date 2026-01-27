package com.example.demo.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.models.adminroles;
import com.example.demo.services.adminpermissionsservice;


@RestController
@RequestMapping("/api/adminroles")
public class adminrolescontroller {

    @Autowired
    private adminroles adminrolesservice;

    // CREATE or UPDATE admin role
    @PostMapping
    public adminroles createAdminRole(
            @Valid @RequestBody adminroles adminRole) {
        return adminpermissionsservice.saveAdminRole(adminRole);
    }

    // GET all admin roles
    @GetMapping
    public List<adminroles> getAllAdminRoles() {
        return adminrolesservice.getAllAdminRoles();
    }

    // GET admin role by ID
    @GetMapping("/{id}")
    public adminroles getAdminRoleById(@PathVariable Integer id) {
        return adminrolesservice.getAdminRoleById(id);
    }

    // DELETE admin role
    @DeleteMapping("/{id}")
    public String deleteAdminRole(@PathVariable Integer id) {
        adminrolesservice.deleteAdminRole(id);
        return "Admin role deleted successfully";
    }
}
