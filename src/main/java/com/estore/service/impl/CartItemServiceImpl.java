package com.estore.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.estore.entity.Cart;
import com.estore.entity.CartItem;
import com.estore.entity.Product;
import com.estore.exception.CartItemException;
import com.estore.exception.ProductException;
import com.estore.repository.CartItemRepository;
import com.estore.repository.CartRepository;
import com.estore.repository.ProductRepository;
import com.estore.request.AddCartItemRequest;
import com.estore.request.UpdateCartItemRequest;
import com.estore.response.CartItemResponse;
import com.estore.service.CartItemService;

@Service
public class CartItemServiceImpl implements CartItemService {

    private final CartItemRepository cartItemRepository;
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    public CartItemServiceImpl(CartItemRepository cartItemRepository,
                               CartRepository cartRepository,
                               ProductRepository productRepository) {

        this.cartItemRepository = cartItemRepository;
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
    }

    @Override
    public CartItemResponse saveCartItem(AddCartItemRequest request)
            throws CartItemException {

        Cart cart = cartRepository.findById(request.getCartId())
                .orElseThrow(() ->
                        new CartItemException("Cart not found"));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() ->
                        new ProductException("Product not found"));

        CartItem existingCartItem = cartItemRepository.isCartItemExist(
                cart,
                product,
                request.getSize());

        if (existingCartItem != null) {

            existingCartItem.setQuantity(
                    existingCartItem.getQuantity()
                            + request.getQuantity());

            existingCartItem.setSubTotal(
                    existingCartItem.getDiscountedPrice()
                            * existingCartItem.getQuantity());

            CartItem updatedItem =
                    cartItemRepository.save(existingCartItem);

            return mapToResponse(updatedItem);
        }

        CartItem cartItem = new CartItem();

        cartItem.setCart(cart);
        cartItem.setProduct(product);
        cartItem.setSize(request.getSize());
        cartItem.setQuantity(request.getQuantity());

        cartItem.setPrice(product.getPrice());

        cartItem.setDiscountedPrice(
                product.getDiscountedPrice());

        cartItem.setSubTotal(
                product.getDiscountedPrice()
                        * request.getQuantity());

        CartItem savedItem =
                cartItemRepository.save(cartItem);

        return mapToResponse(savedItem);
    }

    @Override
    public List<CartItemResponse> getAllCartItems() {

        return cartItemRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public CartItemResponse getCartItemById(Integer id)
            throws CartItemException {

        CartItem cartItem = cartItemRepository.findById(id)
                .orElseThrow(() ->
                        new CartItemException("Cart Item not found"));

        return mapToResponse(cartItem);
    }

    @Override
    public CartItemResponse updateCartItem(Integer id,
                                           UpdateCartItemRequest request)
            throws CartItemException {

        CartItem cartItem = cartItemRepository.findById(id)
                .orElseThrow(() ->
                        new CartItemException("Cart Item not found"));

        cartItem.setQuantity(request.getQuantity());
        cartItem.setSize(request.getSize());

        cartItem.setSubTotal(
                cartItem.getDiscountedPrice()
                        * request.getQuantity());

        CartItem updatedItem =
                cartItemRepository.save(cartItem);

        return mapToResponse(updatedItem);
    }

    @Override
    public void deleteCartItem(Integer id)
            throws CartItemException {

        CartItem cartItem = cartItemRepository.findById(id)
                .orElseThrow(() ->
                        new CartItemException("Cart Item not found"));

        cartItemRepository.delete(cartItem);
    }

    private CartItemResponse mapToResponse(CartItem cartItem) {

        CartItemResponse response =
                new CartItemResponse();

        response.setCartItemId(
                cartItem.getCartItemId());

        response.setCartId(
                cartItem.getCart().getCartId());

        response.setProductId(
                cartItem.getProduct().getId());

        response.setProductName(
                cartItem.getProduct().getTitle());

        response.setImageUrl(
                cartItem.getProduct().getImageUrl());

        response.setSize(
                cartItem.getSize());

        response.setQuantity(
                cartItem.getQuantity());

        response.setPrice(
                cartItem.getPrice());

        response.setDiscountedPrice(
                cartItem.getDiscountedPrice());

        response.setSubTotal(
                cartItem.getSubTotal());

        return response;
    }
}