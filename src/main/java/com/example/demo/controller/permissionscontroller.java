package com.example.demo.controller;

import com.example.demo.models.permissions;
import com.example.demo.services.permissionsservice;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/permissions")
public class permissionscontroller {

    private final permissionsservice permissionsService;

    public permissionscontroller(permissionsservice permissionsService) {
        this.permissionsService = permissionsService;
    }

    // 1️⃣ Create permission
    @PostMapping("/create")
    public ResponseEntity<permissions> createPermission(
            @RequestBody permissions permission) {

        return ResponseEntity.ok(
                permissionsService.createPermission(permission)
        );
    }

    // 2️⃣ Get all permissions
    @GetMapping("/all")
    public ResponseEntity<List<permissions>> getAllPermissions() {
        return ResponseEntity.ok(
                permissionsService.getAllPermissions()
        );
    }

    // 3️⃣ Get permission by ID
    @GetMapping("/{id}")
    public ResponseEntity<permissions> getPermissionById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(
                permissionsService.getPermissionById(id)
        );
    }

    // 4️⃣ Get permission by name
    @GetMapping("/name/{permissionName}")
    public ResponseEntity<permissions> getPermissionByName(
            @PathVariable String permissionName) {

        return ResponseEntity.ok(
                permissionsService.getPermissionByName(permissionName)
        );
    }

    // 5️⃣ Delete permission
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePermission(
            @PathVariable Integer id) {

        permissionsService.deletePermission(id);
        return ResponseEntity.ok("Permission deleted successfully");
    }
}
