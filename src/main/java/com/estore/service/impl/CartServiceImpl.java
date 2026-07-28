package com.estore.service.impl;



import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.estore.entity.Cart;
import com.estore.repository.CartRepository;
import com.estore.service.CartService;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartRepository cartRepository;

    @Override
    public Cart saveCart(Cart cart) {
        return cartRepository.save(cart);
    }

    @Override
    public Iterable<Cart> getAllCarts() {
        return cartRepository.findAll();
    }

    @Override
    public Optional<Cart> getCartById(Integer id) {
        return cartRepository.findById(id);
    }

    @Override
    public String deleteCart(Integer id) {
        cartRepository.deleteById(id);
        return "Cart Deleted Successfully";
    }

    @Override
    public Cart updateCart(Cart cart) {
        return cartRepository.save(cart);
    }
}