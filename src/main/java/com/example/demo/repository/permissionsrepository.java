package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.permissions;

import java.util.Optional;

@Repository
public interface permissionsrepository extends JpaRepository<permissions, Integer> {

    Optional<permissions> findByPermissionName(String permissionName);

    boolean existsByPermissionName(String permissionName);
}
