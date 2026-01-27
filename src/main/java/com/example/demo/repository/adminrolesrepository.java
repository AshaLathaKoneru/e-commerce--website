package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.models.adminroles;

public interface adminrolesrepository 
        extends JpaRepository<adminroles, Integer> {

    // Optional custom method
    adminroles findByRoleName(String roleName);
}
