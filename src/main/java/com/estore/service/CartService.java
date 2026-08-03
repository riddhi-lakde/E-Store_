package com.estore.service;

import java.util.List;
import java.util.Optional;

import com.estore.entity.Cart;

public interface CartService {

    Cart saveCart(Cart cart);

    List<Cart> getAllCarts();

    Optional<Cart> getCartById(Long id);

    Cart updateCart(Long id, Cart cart);

    void deleteCart(Long id);

    Cart findByCartId(Long cartId);

    List<Cart> findByUserId(Long userId);

}