package com.example.demo.services;

import com.example.demo.models.users;
import com.example.demo.models.wishlist;

import java.util.List;

public interface wishlistservice {

    wishlist createWishlist(wishlist w);

    wishlist updateWishlist(Integer id, wishlist w);

    wishlist getWishlistById(Integer id);

    wishlist getWishlistByUser(users user);

    List<wishlist> getAllWishlists();

    void deleteWishlist(Integer id);
}
