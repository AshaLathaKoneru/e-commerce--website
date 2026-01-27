package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.useraddress;
import com.example.demo.models.users;

import java.util.List;

@Repository
public interface useraddressrepository extends JpaRepository<useraddress, Integer> {

    List<useraddress> findByUser(users user);
}
