package com.example.demo.repository;

import com.example.demo.models.usersessions;
import com.example.demo.models.users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface usersessionsrepository extends JpaRepository<usersessions, Integer> {
    List<usersessions> findByUser(users user);
    usersessions findBySessionToken(String sessionToken);
}
