package com.estore.service;

import java.util.List;

import com.estore.exception.CartException;
import com.estore.request.AddCartRequest;
import com.estore.request.UpdateCartRequest;
import com.estore.response.CartResponse;

public interface CartService {

    CartResponse saveCart(AddCartRequest request)
            throws CartException;

    List<CartResponse> getAllCarts();

    CartResponse getCartById(Long id)
            throws CartException;

    CartResponse updateCart(
            Long id,
            UpdateCartRequest request)
            throws CartException;

    void deleteCart(Long id)
            throws CartException;

    CartResponse findByCartId(Long cartId)
            throws CartException;

    CartResponse findByUserId(Long userId)
            throws CartException;

}