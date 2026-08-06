package com.estore.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.estore.exception.CartItemException;
import com.estore.request.AddCartItemRequest;
import com.estore.request.UpdateCartItemRequest;
import com.estore.response.CartItemResponse;
import com.estore.service.CartItemService;

@RestController
@RequestMapping("/api/cart-items")
public class CartItemController {

    private final CartItemService cartItemService;

    public CartItemController(CartItemService cartItemService) {
        this.cartItemService = cartItemService;
    }

    // Add Cart Item
    @PostMapping
    public ResponseEntity<CartItemResponse> saveCartItem(
            @RequestBody AddCartItemRequest request)
            throws CartItemException {

        CartItemResponse response =
                cartItemService.saveCartItem(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get All Cart Items
    @GetMapping
    public ResponseEntity<List<CartItemResponse>> getAllCartItems() {

        List<CartItemResponse> response =
                cartItemService.getAllCartItems();

        return ResponseEntity.ok(response);
    }

    // Get Cart Item By Id
    @GetMapping("/{id}")
    public ResponseEntity<CartItemResponse> getCartItemById(
            @PathVariable Integer id)
            throws CartItemException {

        CartItemResponse response =
                cartItemService.getCartItemById(id);

        return ResponseEntity.ok(response);
    }

    // Update Cart Item
    @PutMapping("/{id}")
    public ResponseEntity<CartItemResponse> updateCartItem(
            @PathVariable Integer id,
            @RequestBody UpdateCartItemRequest request)
            throws CartItemException {

        CartItemResponse response =
                cartItemService.updateCartItem(id, request);

        return ResponseEntity.ok(response);
    }

    // Delete Cart Item
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCartItem(
            @PathVariable Integer id)
            throws CartItemException {

        cartItemService.deleteCartItem(id);

        return ResponseEntity.ok("Cart Item Deleted Successfully");
    }
}