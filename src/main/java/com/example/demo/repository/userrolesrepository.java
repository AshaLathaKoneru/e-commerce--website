package com.example.demo.repository;

import com.example.demo.models.userroles;
import com.example.demo.models.users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface userrolesrepository extends JpaRepository<userroles, Integer> {
    List<userroles> findByUser(users user);
}
