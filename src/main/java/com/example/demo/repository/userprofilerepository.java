package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.userprofile;
import com.example.demo.models.users;

import java.util.Optional;
import java.util.List;

@Repository
public interface userprofilerepository extends JpaRepository<userprofile, Integer> {

    Optional<userprofile> findByUser(users user);

    List<userprofile> findAll();

    void deleteByUser(users user);
}
