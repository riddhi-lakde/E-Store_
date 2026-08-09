package com.estore.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.estore.entity.Cart;
import com.estore.entity.User;
import com.estore.exception.CartException;
import com.estore.exception.UserException;
import com.estore.repository.CartRepository;
import com.estore.repository.UserRepository;
import com.estore.request.AddCartRequest;
import com.estore.request.UpdateCartRequest;
import com.estore.response.CartItemResponse;
import com.estore.response.CartResponse;
import com.estore.service.CartService;

@Service
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final UserRepository userRepository;

    public CartServiceImpl(
            CartRepository cartRepository,
            UserRepository userRepository) {

        this.cartRepository = cartRepository;
        this.userRepository = userRepository;
    }

    @Override
    public CartResponse saveCart(AddCartRequest request)
            throws CartException {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new UserException("User not found"));

        Cart existingCart =
                cartRepository.findByUser_Id(user.getId());

        if (existingCart != null) {
            throw new CartException(
                    "Cart already exists for this user");
        }

        Cart cart = new Cart();

        cart.setUser(user);
        cart.setCreatedTime(LocalDateTime.now());
        cart.setTotalItems(0);
        cart.setTotalPrice(0);
        cart.setTotalDiscountedPrice(0);
        cart.setDiscount(0);

        Cart savedCart = cartRepository.save(cart);

        return mapToResponse(savedCart);
    }

    @Override
    public List<CartResponse> getAllCarts() {

        return cartRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public CartResponse getCartById(Long id)
            throws CartException {

        Cart cart = cartRepository.findById(id)
                .orElseThrow(() ->
                        new CartException("Cart not found"));

        return mapToResponse(cart);
    }

    @Override
    public CartResponse updateCart(
            Long id,
            UpdateCartRequest request)
            throws CartException {

        Cart cart = cartRepository.findById(id)
                .orElseThrow(() ->
                        new CartException("Cart not found"));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new UserException("User not found"));

        cart.setUser(user);
        cart.setTotalItems(request.getTotalItems());
        cart.setTotalPrice(request.getTotalPrice());
        cart.setTotalDiscountedPrice(
                request.getTotalDiscountedPrice());
        cart.setDiscount(request.getDiscount());

        Cart updatedCart =
                cartRepository.save(cart);

        return mapToResponse(updatedCart);
    }

    @Override
    public void deleteCart(Long id)
            throws CartException {

        Cart cart = cartRepository.findById(id)
                .orElseThrow(() ->
                        new CartException("Cart not found"));

        cartRepository.delete(cart);
    }

    @Override
    public CartResponse findByCartId(Long cartId)
            throws CartException {

        Cart cart =
                cartRepository.findByCartId(cartId);

        if (cart == null) {
            throw new CartException("Cart not found");
        }

        return mapToResponse(cart);
    }

    @Override
    public CartResponse findByUserId(Long userId)
            throws CartException {

        Cart cart =
                cartRepository.findByUser_Id(userId);

        if (cart == null) {
            throw new CartException("Cart not found");
        }

        return mapToResponse(cart);
    }

    private CartResponse mapToResponse(Cart cart) {

        CartResponse response =
                new CartResponse();

        response.setCartId(cart.getCartId());

        if (cart.getUser() != null) {
            response.setUserId(
                    cart.getUser().getId());
        }

        response.setTotalItems(
                cart.getTotalItems());

        response.setTotalPrice(
                cart.getTotalPrice());

        response.setTotalDiscountedPrice(
                cart.getTotalDiscountedPrice());

        response.setDiscount(
                cart.getDiscount());

        response.setCreatedTime(
                cart.getCreatedTime());

        List<CartItemResponse> items =
                cart.getCartItems()
                        .stream()
                        .map(item -> {

                            CartItemResponse dto =
                                    new CartItemResponse();

                            dto.setCartItemId(
                                    item.getCartItemId());

                            dto.setCartId(
                                    cart.getCartId());

                            dto.setProductId(
                                    item.getProduct().getId());

                            dto.setProductName(
                                    item.getProduct().getTitle());

                            dto.setImageUrl(
                                    item.getProduct().getImageUrl());

                            dto.setSize(
                                    item.getSize());

                            dto.setQuantity(
                                    item.getQuantity());

                            dto.setPrice(
                                    item.getPrice());

                            dto.setDiscountedPrice(
                                    item.getDiscountedPrice());

                            dto.setSubTotal(
                                    item.getSubTotal());

                            return dto;
                        })
                        .toList();

        response.setCartItems(items);

        return response;
    }
}