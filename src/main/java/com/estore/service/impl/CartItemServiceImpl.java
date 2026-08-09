package com.estore.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.estore.entity.Cart;
import com.estore.entity.CartItem;
import com.estore.entity.Product;
import com.estore.entity.User;
import com.estore.exception.CartItemException;
import com.estore.exception.ProductException;
import com.estore.repository.CartItemRepository;
import com.estore.repository.CartRepository;
import com.estore.repository.ProductRepository;
import com.estore.repository.UserRepository;
import com.estore.request.AddCartItemRequest;
import com.estore.request.UpdateCartItemRequest;
import com.estore.response.CartItemResponse;
import com.estore.service.CartItemService;

@Service
public class CartItemServiceImpl implements CartItemService {

    private final CartItemRepository cartItemRepository;
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public CartItemServiceImpl(
            CartItemRepository cartItemRepository,
            CartRepository cartRepository,
            ProductRepository productRepository,
            UserRepository userRepository) {

        this.cartItemRepository = cartItemRepository;
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    @Override
    public CartItemResponse saveCartItem(
            String email,
            AddCartItemRequest request)
            throws CartItemException {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            throw new CartItemException("User not found");
        }

        Cart cart = cartRepository.findByUser_Id(user.getId());

        if (cart == null) {
            throw new CartItemException("Cart not found");
        }

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() ->
                        new ProductException("Product not found"));

        CartItem existingCartItem =
                cartItemRepository.isCartItemExist(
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

            updateCartTotals(cart);

            return mapToResponse(updatedItem);
        }

        CartItem cartItem = new CartItem();

        cartItem.setCart(cart);

        cartItem.setProduct(product);

        cartItem.setSize(request.getSize());

        cartItem.setQuantity(request.getQuantity());

        cartItem.setPrice(product.getPrice());

        cartItem.setDiscountedPrice(product.getDiscountedPrice());

        cartItem.setSubTotal(
                product.getDiscountedPrice()
                        * request.getQuantity());

        CartItem savedItem =
                cartItemRepository.save(cartItem);

        cart.getCartItems().add(savedItem);

        updateCartTotals(cart);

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

        CartItem cartItem =
                cartItemRepository.findById(id)
                        .orElseThrow(() ->
                                new CartItemException("Cart Item not found"));

        return mapToResponse(cartItem);
    }

    @Override
    public CartItemResponse updateCartItem(
            Integer id,
            UpdateCartItemRequest request)
            throws CartItemException {

        CartItem cartItem =
                cartItemRepository.findById(id)
                        .orElseThrow(() ->
                                new CartItemException("Cart Item not found"));

        cartItem.setQuantity(request.getQuantity());

        cartItem.setSize(request.getSize());

        cartItem.setSubTotal(
                cartItem.getDiscountedPrice()
                        * request.getQuantity());

        CartItem updatedItem =
                cartItemRepository.save(cartItem);

        updateCartTotals(cartItem.getCart());

        return mapToResponse(updatedItem);
    }

    @Override
    public void deleteCartItem(Integer id)
            throws CartItemException {

        CartItem cartItem =
                cartItemRepository.findById(id)
                        .orElseThrow(() ->
                                new CartItemException("Cart Item not found"));

        Cart cart = cartItem.getCart();

        cartItemRepository.delete(cartItem);

        cart.getCartItems().remove(cartItem);

        updateCartTotals(cart);
    }

    private void updateCartTotals(Cart cart) {

        int totalItems = 0;

        double totalPrice = 0;

        int totalDiscountedPrice = 0;

        int discount = 0;

        for (CartItem item : cart.getCartItems()) {

            totalItems += item.getQuantity();

            totalPrice +=
                    item.getPrice()
                            * item.getQuantity();

            totalDiscountedPrice +=
                    item.getDiscountedPrice()
                            * item.getQuantity();

            discount +=
                    (item.getPrice()
                            - item.getDiscountedPrice())
                            * item.getQuantity();
        }

        cart.setTotalItems(totalItems);

        cart.setTotalPrice(totalPrice);

        cart.setTotalDiscountedPrice(totalDiscountedPrice);

        cart.setDiscount(discount);

        cartRepository.save(cart);
    }

    private CartItemResponse mapToResponse(CartItem cartItem) {

        CartItemResponse response =
                new CartItemResponse();

        response.setCartItemId(cartItem.getCartItemId());

        response.setCartId(cartItem.getCart().getCartId());

        response.setProductId(cartItem.getProduct().getId());

        response.setProductName(
                cartItem.getProduct().getTitle());

        response.setImageUrl(
                cartItem.getProduct().getImageUrl());

        response.setSize(cartItem.getSize());

        response.setQuantity(cartItem.getQuantity());

        response.setPrice(cartItem.getPrice());

        response.setDiscountedPrice(
                cartItem.getDiscountedPrice());

        response.setSubTotal(cartItem.getSubTotal());

        return response;
    }
}