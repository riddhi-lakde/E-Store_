package com.estore.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.estore.entity.Cart;
import com.estore.entity.CartItem;
import com.estore.entity.Product;

public interface CartItemRepository extends JpaRepository<CartItem, Integer> {

	@Query("""
			SELECT ci
			FROM CartItem ci
			WHERE ci.cart = :cart
			AND ci.product = :product
			AND (
			    (:size IS NULL AND ci.size IS NULL)
			    OR ci.size = :size
			)
			""")
			CartItem isCartItemExist(
			        @Param("cart") Cart cart,
			        @Param("product") Product product,
			        @Param("size") String size);

}