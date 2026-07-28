package com.estore.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.estore.entity.Cart;

@Repository
public interface CartRepository extends JpaRepository<Cart, Integer> {

    // Find Cart by Cart ID
    Cart findByCartId(Integer cartId);

    // Find Carts by User ID
    List<Cart> findByUserId(Integer userId);

}