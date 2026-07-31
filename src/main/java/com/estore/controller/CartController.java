package com.estore.controller;

import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.estore.entity.Cart;
import com.estore.service.CartService;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    // Save Cart
    @PostMapping("/save")
    public Cart saveCart(@RequestBody Cart cart) {
        return cartService.saveCart(cart);
    }

    // Get All Carts
    @GetMapping("/all")
    public Iterable<Cart> getAllCarts() {
        return cartService.getAllCarts();
    }

    // Get Cart By Id
    @GetMapping("/{id}")
    public Optional<Cart> getCartById(@PathVariable Integer id) {
        return cartService.getCartById(id);
    }

    // Delete Cart
    @DeleteMapping("/delete/{id}")
    public String deleteCart(@PathVariable Integer id) {
    	cartService.deleteCart(id);
        return "Cart Deleted Successfully";
    }

    // Update Cart
    @PutMapping("/update")
    public Cart updateCart(@RequestBody Cart cart) {
        return cartService.updateCart(cart);
    }
}