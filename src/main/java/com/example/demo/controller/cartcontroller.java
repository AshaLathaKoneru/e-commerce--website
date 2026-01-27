package com.example.demo.controller;

import com.example.demo.models.cart;
import com.example.demo.models.users;
import com.example.demo.services.CartService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class cartcontroller {

    private final CartService cartService;

    public cartcontroller(CartService cartService) {
        this.cartService = cartService;
    }

    // Get cart by user
    @GetMapping("/{userId}")
    public ResponseEntity<cart> getCart(@PathVariable Integer userId) {

        // You should fetch user from UserService / UserRepository
        users user = new users();
        user.setId(userId);

        cart cart = cartService.getCartByUser(user);
        return ResponseEntity.ok(cart);
    }

    // Clear cart
    @PutMapping("/clear/{userId}")
    public ResponseEntity<String> clearCart(@PathVariable Integer userId) {

        users user = new users();
        user.setId(userId);

        cart cart = cartService.getCartByUser(user);
        cartService.clearCart(cart);

        return ResponseEntity.ok("Cart cleared successfully");
    }
}
