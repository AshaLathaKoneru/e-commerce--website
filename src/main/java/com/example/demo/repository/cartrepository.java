package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.cart;
import com.example.demo.models.users;

import java.util.Optional;

@Repository
public interface cartrepository extends JpaRepository<cart, Integer> {

    Optional<cart> findByUser(users user);

}
