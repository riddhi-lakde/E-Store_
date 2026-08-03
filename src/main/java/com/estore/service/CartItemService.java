package com.estore.service;

import java.util.List;
import java.util.Optional;

import com.estore.entity.Cart;
import com.estore.entity.CartItem;
import com.estore.entity.Product;

public interface CartItemService {

    CartItem saveCartItem(CartItem cartItem);

    List<CartItem> getAllCartItems();

    Optional<CartItem> getCartItemById(Integer id);

    CartItem updateCartItem(CartItem cartItem);

    String deleteCartItem(Integer id);

    CartItem isCartItemExist(Cart cart, Product product, String size, Long userId);

}