package com.estore.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.estore.entity.Cart;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {

    Cart findByCartId(Long cartId);

    List<Cart> findByUser_Id(Long userId);

}