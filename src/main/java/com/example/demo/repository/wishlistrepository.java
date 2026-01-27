package com.example.demo.repository;

import com.example.demo.models.users;
import com.example.demo.models.wishlist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface wishlistrepository extends JpaRepository<wishlist, Integer> {

    // Find wishlist by user
    wishlist findByUser(users user);
}
