package com.estore.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.estore.entity.Cart;
import com.estore.repository.CartRepository;
import com.estore.service.CartService;

@Service
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;

    public CartServiceImpl(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    @Override
    public Cart saveCart(Cart cart) {
        return cartRepository.save(cart);
    }

    @Override
    public List<Cart> getAllCarts() {
        return cartRepository.findAll();
    }

    @Override
    public Optional<Cart> getCartById(Long id) {
        return cartRepository.findById(id);
    }

    @Override
    public Cart updateCart(Long id, Cart cart) {

        Cart existingCart = cartRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Cart not found with id : " + id));

        existingCart.setUser(cart.getUser());
        existingCart.setCartItems(cart.getCartItems());
        existingCart.setTotalPrice(cart.getTotalPrice());
        existingCart.setCreatedTime(cart.getCreatedTime());
        existingCart.setTotalItems(cart.getTotalItems());
        existingCart.setTotalDiscountedPrice(cart.getTotalDiscountedPrice());
        existingCart.setDiscount(cart.getDiscount());

        return cartRepository.save(existingCart);
    }

    @Override
    public void deleteCart(Long id) {
        cartRepository.deleteById(id);
    }

    @Override
    public Cart findByCartId(Long cartId) {
        return cartRepository.findByCartId(cartId);
    }

    @Override
    public List<Cart> findByUserId(Long userId) {
        return cartRepository.findByUser_Id(userId);
    }
}