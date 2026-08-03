package com.estore.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.estore.entity.Cart;
import com.estore.service.CartService;

@RestController
@RequestMapping("/api/carts")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping
    public Cart saveCart(@RequestBody Cart cart) {
        return cartService.saveCart(cart);
    }

    @GetMapping
    public List<Cart> getAllCarts() {
        return cartService.getAllCarts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cart> getCartById(@PathVariable Long id) {

        Optional<Cart> cart = cartService.getCartById(id);

        return cart.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cart> updateCart(@PathVariable Long id,
                                           @RequestBody Cart cart) {

        Cart updatedCart = cartService.updateCart(id, cart);

        return ResponseEntity.ok(updatedCart);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCart(@PathVariable Long id) {

        cartService.deleteCart(id);

        return ResponseEntity.ok("Cart deleted successfully");
    }

    @GetMapping("/cart/{cartId}")
    public ResponseEntity<Cart> findByCartId(@PathVariable Long cartId) {

        Cart cart = cartService.findByCartId(cartId);

        if (cart == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(cart);
    }

    @GetMapping("/user/{userId}")
    public List<Cart> findByUserId(@PathVariable Long userId) {
        return cartService.findByUserId(userId);
    }
}