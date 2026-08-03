package com.estore.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.estore.entity.Cart;
import com.estore.entity.CartItem;
import com.estore.entity.Product;
import com.estore.service.CartItemService;

@RestController
@RequestMapping("/cart-items")
public class CartItemController {

    @Autowired
    private CartItemService cartItemService;

    @PostMapping
    public CartItem saveCartItem(@RequestBody CartItem cartItem) {

        return cartItemService.saveCartItem(cartItem);
    }

    @GetMapping
    public List<CartItem> getAllCartItems() {

        return cartItemService.getAllCartItems();
    }

    @GetMapping("/{id}")
    public Optional<CartItem> getCartItemById(@PathVariable Integer id) {

        return cartItemService.getCartItemById(id);
    }

    @PutMapping
    public CartItem updateCartItem(@RequestBody CartItem cartItem) {

        return cartItemService.updateCartItem(cartItem);
    }

    @DeleteMapping("/{id}")
    public String deleteCartItem(@PathVariable Integer id) {

        return cartItemService.deleteCartItem(id);
    }

    @GetMapping("/check")
    public CartItem isCartItemExist(
            @RequestParam Cart cart,
            @RequestParam Product product,
            @RequestParam String size,
            @RequestParam Long userId) {

        return cartItemService.isCartItemExist(cart, product, size, userId);
    }

}