package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.models.auditlogs;

public interface auditlogsrepository
        extends JpaRepository<auditlogs, Integer> {
}
