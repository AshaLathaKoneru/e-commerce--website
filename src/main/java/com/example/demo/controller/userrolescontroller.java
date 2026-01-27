package com.example.demo.controller;

import com.example.demo.models.userroles;
import com.example.demo.models.users;
import com.example.demo.services.userrolesservice;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user-roles")
public class userrolescontroller {

    private final userrolesservice userRolesService;

    public userrolescontroller(userrolesservice userRolesService) {
        this.userRolesService = userRolesService;
    }

    // Create a role
    @PostMapping("/create")
    public ResponseEntity<userroles> createRole(@RequestBody userroles role) {
        return ResponseEntity.ok(userRolesService.createRole(role));
    }

    // Update a role
    @PutMapping("/{id}")
    public ResponseEntity<userroles> updateRole(@PathVariable Integer id, @RequestBody userroles role) {
        return ResponseEntity.ok(userRolesService.updateRole(id, role));
    }

    // Get role by ID
    @GetMapping("/{id}")
    public ResponseEntity<userroles> getRoleById(@PathVariable Integer id) {
        return ResponseEntity.ok(userRolesService.getRoleById(id));
    }

    // Get roles by user ID
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<userroles>> getRolesByUser(@PathVariable Integer userId) {
        users user = new users();
        user.setId(userId);
        return ResponseEntity.ok(userRolesService.getRolesByUser(user));
    }

    // Get all roles
    @GetMapping("/all")
    public ResponseEntity<List<userroles>> getAllRoles() {
        return ResponseEntity.ok(userRolesService.getAllRoles());
    }

    // Delete role
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRole(@PathVariable Integer id) {
        userRolesService.deleteRole(id);
        return ResponseEntity.ok("Role deleted successfully");
    }
}
