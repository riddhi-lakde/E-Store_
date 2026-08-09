package com.estore.entity;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "cart")
@JsonPropertyOrder({
    "cartId",
    "user",
    "cartItems",
    "totalPrice",
    "createdTime",
    "totalItems",
    "totalDiscountedPrice",
    "discount"
})
public class Cart {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "cart_id")
	private Long cartId;

	@OneToOne
	@JoinColumn(name = "user_id", unique = true)
	private User user;

	@JsonIgnore
	@OneToMany(mappedBy = "cart",
	           cascade = CascadeType.ALL,
	           orphanRemoval = true)
	private Set<CartItem> cartItems = new HashSet<>();

    @Column(name = "total_price")
    private double totalPrice;

    @Column(name = "created_time")
    private LocalDateTime createdTime;

    @Column(name = "total_items")
    private int totalItems;

    private int totalDiscountedPrice;

    private int discount;

    // Default Constructor
    public Cart() {
    }

    // Parameterized Constructor
    public Cart(Long cartId, User user, Set<CartItem> cartItems,
            double totalPrice, LocalDateTime createdTime,
            int totalItems, int totalDiscountedPrice, int discount) {
    this.cartId = cartId;
    this.user = user;
    this.cartItems = cartItems;
    this.totalPrice = totalPrice;
    this.createdTime = createdTime;
    this.totalItems = totalItems;
    this.totalDiscountedPrice = totalDiscountedPrice;
    this.discount = discount;
}

    public Long getCartId() {
        return cartId;
    }

    public void setCartId(Long cartId) {
        this.cartId = cartId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Set<CartItem> getCartItems() {
        return cartItems;
    }

    public void setCartItems(Set<CartItem> cartItems) {
        this.cartItems = cartItems;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public LocalDateTime getCreatedTime() {
        return createdTime;
    }

    public void setCreatedTime(LocalDateTime createdTime) {
        this.createdTime = createdTime;
    }

    public int getTotalItems() {
        return totalItems;
    }

    public void setTotalItems(int totalItems) {
        this.totalItems = totalItems;
    }

    public int getTotalDiscountedPrice() {
        return totalDiscountedPrice;
    }

    public void setTotalDiscountedPrice(int totalDiscountedPrice) {
        this.totalDiscountedPrice = totalDiscountedPrice;
    }

    public int getDiscount() {
        return discount;
    }

    public void setDiscount(int discount) {
        this.discount = discount;
    }
}