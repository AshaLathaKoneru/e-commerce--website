package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.notifications;
import com.example.demo.models.users;
import com.example.demo.models.adminusers;

import java.util.List;

@Repository
public interface notificationsrepository extends JpaRepository<notifications, Integer> {

    List<notifications> findByUser(users user);

    List<notifications> findByAdmin(adminusers admin);

    List<notifications> findByIsRead(Boolean isRead);
}
