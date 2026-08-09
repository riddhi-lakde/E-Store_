package com.estore.service;

import java.util.List;

import com.estore.exception.CartItemException;
import com.estore.request.AddCartItemRequest;
import com.estore.request.UpdateCartItemRequest;
import com.estore.response.CartItemResponse;

public interface CartItemService {

	CartItemResponse saveCartItem(
	        String email,
	        AddCartItemRequest request)
	        throws CartItemException;

    List<CartItemResponse> getAllCartItems();

    CartItemResponse getCartItemById(Integer id)
            throws CartItemException;

    CartItemResponse updateCartItem(
            Integer id,
            UpdateCartItemRequest request)
            throws CartItemException;

    void deleteCartItem(Integer id)
            throws CartItemException;
}