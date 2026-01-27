package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.feedbacks;
import com.example.demo.models.users;

import java.util.List;

@Repository
public interface feedbackrepository extends JpaRepository<feedbacks, Integer> {

    List<feedbacks> findByUser(users user);

    List<feedbacks> findByStatus(String status);
}
