package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.models.adminusers;

public interface adminusersrepository
        extends JpaRepository<adminusers, Integer> {

    // Optional custom methods
    Optional<adminusers> findByUsername(String username);
    Optional<adminusers> findByEmail(String email);
}

