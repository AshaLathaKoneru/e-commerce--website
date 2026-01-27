package com.example.demo.services;

import com.example.demo.models.cart;
import com.example.demo.models.users;

public interface CartService {

    cart createCart(users user);

    cart getCartByUser(users user);

    cart updateCart(cart cart);

    void clearCart(cart cart);

}
