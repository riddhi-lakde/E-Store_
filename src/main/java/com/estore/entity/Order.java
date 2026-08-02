package com.estore.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.estore.user.domain.OrderStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_id")
    private String orderId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @OneToMany(
        mappedBy = "order",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    private List<OrderItem> orderItems = new ArrayList<>();

    @Column(name = "order_date")
    private LocalDateTime orderDate;

    @Column(name = "delivery_date")
    private LocalDateTime deliveryDate;

    @OneToOne
    @JoinColumn(name = "shipping_address_address_id")
    private Address shippingAddress;

<<<<<<< HEAD
=======
    @Column(name = "total_amount")
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
    private double totalAmount;

    @Column(name = "total_discounted_price")
    private Integer totalDiscountedPrice;

    @Column(name = "discount")
    private Integer discount;

    @Enumerated(EnumType.STRING)
    @Column(name = "order_status")
    private OrderStatus orderStatus;

    @Column(name = "total_item")
    private int totalItem;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

<<<<<<< HEAD
=======
    public Order() {
    }
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git

<<<<<<< HEAD
    // Default Constructor

    public Order() {
    }


    // Parameterized Constructor

    public Order(Long id,
                 String orderId,
                 User user,
                 List<OrderItem> orderItems,
                 LocalDateTime orderDate,
                 LocalDateTime deliveryDate,
                 Address shippingAddress,
                 double totalAmount,
                 Integer totalDiscountedPrice,
                 Integer discount,
                 OrderStatus orderStatus,
                 int totalItem,
=======
    public Order(Long id, String orderId, User user, List<OrderItem> orderItems,
                 LocalDateTime orderDate, LocalDateTime deliveryDate,
                 Address shippingAddress, double totalAmount,
                 Integer totalDiscountedPrice, Integer discount,
                 OrderStatus orderStatus, int totalItem,
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
                 LocalDateTime createdAt) {

        this.id = id;
        this.orderId = orderId;
        this.user = user;
        this.orderItems = orderItems;
        this.orderDate = orderDate;
        this.deliveryDate = deliveryDate;
        this.shippingAddress = shippingAddress;
        this.totalAmount = totalAmount;
        this.totalDiscountedPrice = totalDiscountedPrice;
        this.discount = discount;
        this.orderStatus = orderStatus;
        this.totalItem = totalItem;
        this.createdAt = createdAt;
    }


    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

<<<<<<< HEAD

=======
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

<<<<<<< HEAD

=======
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
    public List<OrderItem> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }

<<<<<<< HEAD

=======
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

<<<<<<< HEAD

=======
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
    public LocalDateTime getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(LocalDateTime deliveryDate) {
        this.deliveryDate = deliveryDate;
    }


    public Address getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(Address shippingAddress) {
        this.shippingAddress = shippingAddress;
    }


    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }


    public Integer getTotalDiscountedPrice() {
        return totalDiscountedPrice;
    }

    public void setTotalDiscountedPrice(Integer totalDiscountedPrice) {
        this.totalDiscountedPrice = totalDiscountedPrice;
    }


    public Integer getDiscount() {
        return discount;
    }

    public void setDiscount(Integer discount) {
        this.discount = discount;
    }


    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }


    public int getTotalItem() {
        return totalItem;
    }

    public void setTotalItem(int totalItem) {
        this.totalItem = totalItem;
    }


    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }


    // toString

    @Override
    public String toString() {
<<<<<<< HEAD
        return "Order [id=" + id
                + ", orderId=" + orderId
                + ", user=" + user
                + ", orderItems=" + orderItems
                + ", orderDate=" + orderDate
                + ", deliveryDate=" + deliveryDate
                + ", shippingAddress=" + shippingAddress
                + ", totalAmount=" + totalAmount
                + ", totalDiscountedPrice=" + totalDiscountedPrice
                + ", discount=" + discount
                + ", orderStatus=" + orderStatus
                + ", totalItem=" + totalItem
                + ", createdAt=" + createdAt
                + "]";
=======
        return "Order{" +
                "id=" + id +
                ", orderId='" + orderId + '\'' +
                ", user=" + user +
                ", orderItems=" + orderItems +
                ", orderDate=" + orderDate +
                ", deliveryDate=" + deliveryDate +
                ", shippingAddress=" + shippingAddress +
                ", totalAmount=" + totalAmount +
                ", totalDiscountedPrice=" + totalDiscountedPrice +
                ", discount=" + discount +
                ", orderStatus=" + orderStatus +
                ", totalItem=" + totalItem +
                ", createdAt=" + createdAt +
                '}';
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
    }
}