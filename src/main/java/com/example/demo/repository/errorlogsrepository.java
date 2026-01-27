package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.errorlogs;

import java.util.List;

@Repository
public interface errorlogsrepository extends JpaRepository<errorlogs, Integer> {

    List<errorlogs> findByModule(String module);

    List<errorlogs> findByErrorCode(String errorCode);
}
