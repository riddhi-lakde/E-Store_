package com.estore.service;


import java.util.Optional;


import com.estore.entity.Cart;

public interface CartService {

    Cart saveCart(Cart cart);

    Iterable<Cart> getAllCarts();

    Optional<Cart> getCartById(Integer id);

    String deleteCart(Integer id);

    Cart updateCart(Cart cart);
}
