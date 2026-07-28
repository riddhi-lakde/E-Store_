package com.estore.service;

import java.util.Optional;

import com.estore.entity.CartItem;

public interface CartItemService {

    CartItem saveCartItem(CartItem cartItem);

    Iterable<CartItem> getAllCartItems();

    Optional<CartItem> getCartItemById(Integer id);

    String deleteCartItem(Integer id);

    CartItem updateCartItem(CartItem cartItem);
}