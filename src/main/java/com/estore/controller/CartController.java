package com.estore.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.estore.exception.CartException;
import com.estore.request.AddCartRequest;
import com.estore.request.UpdateCartRequest;
import com.estore.response.CartResponse;
import com.estore.service.CartService;

@RestController
@RequestMapping("/api/carts")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    // ===========================
    // Create Cart
    // ===========================
    @PostMapping
    public ResponseEntity<CartResponse> saveCart(
            @RequestBody AddCartRequest request)
            throws CartException {

        CartResponse response = cartService.saveCart(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // ===========================
    // Get All Carts
    // ===========================
    @GetMapping
    public ResponseEntity<List<CartResponse>> getAllCarts() {

        List<CartResponse> response = cartService.getAllCarts();

        return ResponseEntity.ok(response);
    }

    // ===========================
    // Get Cart By Id
    // ===========================
    @GetMapping("/{id}")
    public ResponseEntity<CartResponse> getCartById(
            @PathVariable Long id)
            throws CartException {

        CartResponse response = cartService.getCartById(id);

        return ResponseEntity.ok(response);
    }

    // ===========================
    // Update Cart
    // ===========================
    @PutMapping("/{id}")
    public ResponseEntity<CartResponse> updateCart(
            @PathVariable Long id,
            @RequestBody UpdateCartRequest request)
            throws CartException {

        CartResponse response =
                cartService.updateCart(id, request);

        return ResponseEntity.ok(response);
    }

    // ===========================
    // Delete Cart
    // ===========================
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCart(
            @PathVariable Long id)
            throws CartException {

        cartService.deleteCart(id);

        return ResponseEntity.ok("Cart deleted successfully.");
    }

    // ===========================
    // Find Cart By Cart Id
    // ===========================
    @GetMapping("/cart/{cartId}")
    public ResponseEntity<CartResponse> findByCartId(
            @PathVariable Long cartId)
            throws CartException {

        CartResponse response =
                cartService.findByCartId(cartId);

        return ResponseEntity.ok(response);
    }

    // ===========================
    // Find Cart By User Id
    // ===========================
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<CartResponse>> findByUserId(
            @PathVariable Long userId) {

        List<CartResponse> response =
                cartService.findByUserId(userId);

        return ResponseEntity.ok(response);
    }

}