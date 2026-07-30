package com.estore.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "cart_item")
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cart_item_id")
    private Integer cartItemId;

    @JsonIgnore
	@ManyToOne
	private Cart cart;

	@ManyToOne
	private Product product;
	
	private String size;

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "price")
    private double price;
    
    private int discountedPrice;

    @Column(name = "sub_total")
    private double subTotal;
    
    private long userId;

    // Default Constructor
    public CartItem() {
    }

	public Integer getCartItemId() {
		return cartItemId;
	}

	public void setCartItemId(Integer cartItemId) {
		this.cartItemId = cartItemId;
	}

	public Cart getCart() {
		return cart;
	}

	public void setCart(Cart cart) {
		this.cart = cart;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public String getSize() {
		return size;
	}

	public void setSize(String size) {
		this.size = size;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getDiscountedPrice() {
		return discountedPrice;
	}

	public void setDiscountedPrice(int discountedPrice) {
		this.discountedPrice = discountedPrice;
	}

	public double getSubTotal() {
		return subTotal;
	}

	public void setSubTotal(double subTotal) {
		this.subTotal = subTotal;
	}

	public long getUserId() {
		return userId;
	}

	public void setUserId(long userId) {
		this.userId = userId;
	}

	public CartItem(Integer cartItemId, Cart cart, Product product, String size, Integer quantity, double price,
			int discountedPrice, double subTotal, long userId) {
		super();
		this.cartItemId = cartItemId;
		this.cart = cart;
		this.product = product;
		this.size = size;
		this.quantity = quantity;
		this.price = price;
		this.discountedPrice = discountedPrice;
		this.subTotal = subTotal;
		this.userId = userId;
	}

//	@Override
//	public int hashCode() {
//		return Objects.hash(cart, cartItemId, discountedPrice, price, product, quantity, size, subTotal, userId);
//	}
//
//	@Override
//	public boolean equals(Object obj) {
//		if (this == obj)
//			return true;
//		if (obj == null)
//			return false;
//		if (getClass() != obj.getClass())
//			return false;
//		CartItem other = (CartItem) obj;
//		return Objects.equals(cart, other.cart) && Objects.equals(cartItemId, other.cartItemId)
//				&& discountedPrice == other.discountedPrice
//				&& Double.doubleToLongBits(price) == Double.doubleToLongBits(other.price)
//				&& Objects.equals(product, other.product) && Objects.equals(quantity, other.quantity)
//				&& Objects.equals(size, other.size)
//				&& Double.doubleToLongBits(subTotal) == Double.doubleToLongBits(other.subTotal)
//				&& userId == other.userId;
//	}

   
    
    

}