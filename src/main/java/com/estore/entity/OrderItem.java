package com.estore.entity;

import java.time.LocalDateTime;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "order_item")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_item_id")
    private Long orderItemId;
    //@JsonIgnore
    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;

    //@JsonIgnore
    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;
	@JsonIgnore
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Column(length = 20)
    private String size;

    private int quantity;

    @Column(nullable = false)
    private double price;

    @Column(name = "discounted_price")
    private double discountedPrice;

    @Column(name = "delivery_date")
    private LocalDateTime deliveryDate;

    public OrderItem() {
    }

    public OrderItem(Order order, Product product, User user, String size,
                     int quantity, double price, double discountedPrice,
                     LocalDateTime deliveryDate) {
        this.order = order;
        this.product = product;
        this.user = user;
        this.size = size;
        this.quantity = quantity;
        this.price = price;
        this.discountedPrice = discountedPrice;
        this.deliveryDate = deliveryDate;
    }

    public Long getOrderItemId() {
        return orderItemId;
    }

    public void setOrderItemId(Long orderItemId) {
        this.orderItemId = orderItemId;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getDiscountedPrice() {
        return discountedPrice;
    }

    public void setDiscountedPrice(double discountedPrice) {
        this.discountedPrice = discountedPrice;
    }

    public LocalDateTime getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(LocalDateTime deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderItemId, order, product, user, size,
                quantity, price, discountedPrice, deliveryDate);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof OrderItem))
            return false;

        OrderItem other = (OrderItem) obj;

        return Objects.equals(orderItemId, other.orderItemId)
                && Objects.equals(order, other.order)
                && Objects.equals(product, other.product)
                && Objects.equals(user, other.user)
                && Objects.equals(size, other.size)
                && quantity == other.quantity
                && Double.compare(price, other.price) == 0
                && Double.compare(discountedPrice, other.discountedPrice) == 0
                && Objects.equals(deliveryDate, other.deliveryDate);
    }

    @Override
    public String toString() {
        return "OrderItem [orderItemId=" + orderItemId
                + ", order=" + (order != null ? order.getOrderId() : null)
                + ", product=" + (product != null ? product.getId() : null)
                + ", user=" + (user != null ? user.getId() : null)
                + ", size=" + size
                + ", quantity=" + quantity
                + ", price=" + price
                + ", discountedPrice=" + discountedPrice
                + ", deliveryDate=" + deliveryDate + "]";
    }
}