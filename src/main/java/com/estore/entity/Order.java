package com.estore.entity;

<<<<<<< Upstream, based on branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git



import com.estore.user.domain.OrderStatus;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.ArrayList;

import java.util.List;

=======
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
>>>>>>> c3f048b Added ProductController

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

<<<<<<< Upstream, based on branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
    @Column(name="order_id")
    private String orderId;
  
    @ManyToOne
    private User user;
=======
    @Column(name = "order_id")
    private String orderId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> orderItems = new ArrayList<>();

    @Column(name = "order_date")
    private LocalDateTime orderDate;

    @Column(name = "delivery_date")
    private LocalDateTime deliveryDate;

    @OneToOne
    @JoinColumn(name = "shipping_address_address_id")
    private Address shippingAddress;
>>>>>>> c3f048b Added ProductController

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> orderItems = new ArrayList<>();

    private LocalDateTime orderDate;

    private LocalDateTime deliveryDate;

    @OneToOne
    private Address shippingAddress;

//    @Embedded
//    private PaymentDetails paymentDetails=new PaymentDetails();

    private double totalAmount;
    
    public Order(Long id, String orderId, User user, List<OrderItem> orderItems, LocalDateTime orderDate,
			LocalDateTime deliveryDate, Address shippingAddress, double totalAmount, Integer totalDiscountedPrice,
			Integer discount, OrderStatus orderStatus, int totalItem, LocalDateTime createdAt) {
		super();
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

<<<<<<< Upstream, based on branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
	public double getTotalAmount() {
		return totalAmount;
	}
=======
    @Column(name = "total_discounted_price")
    private Integer totalDiscountedPrice;
>>>>>>> c3f048b Added ProductController

<<<<<<< Upstream, based on branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public Integer getDiscount() {
		return discount;
	}

	public void setDiscount(Integer discount) {
		this.discount = discount;
	}

	private Integer totalDiscountedPrice;
    
    private Integer discount;

    private OrderStatus orderStatus;
    
    private int totalItem;
    
=======
    @Column(name = "discount")
    private Integer discount;

    @Enumerated(EnumType.STRING)
    @Column(name = "order_status")
    private OrderStatus orderStatus;

    @Column(name = "total_item")
    private int totalItem;

    @Column(name = "created_at")
>>>>>>> c3f048b Added ProductController
    private LocalDateTime createdAt;

    public Order() {
		
	}

<<<<<<< Upstream, based on branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
=======
    public Order(Long id, String orderId, User user, List<OrderItem> orderItems,
                 LocalDateTime orderDate, LocalDateTime deliveryDate,
                 Address shippingAddress, double totalAmount,
                 Integer totalDiscountedPrice, Integer discount,
                 OrderStatus orderStatus, int totalItem,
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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrderId() {
        return orderId;
    }
>>>>>>> c3f048b Added ProductController

<<<<<<< Upstream, based on branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
=======
    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
>>>>>>> c3f048b Added ProductController

<<<<<<< Upstream, based on branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
	public int getTotalItem() {
		return totalItem;
	}
=======
    public User getUser() {
        return user;
    }
>>>>>>> c3f048b Added ProductController

<<<<<<< Upstream, based on branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
	public void setTotalItem(int totalItem) {
		this.totalItem = totalItem;
	}
=======
    public void setUser(User user) {
        this.user = user;
    }
>>>>>>> c3f048b Added ProductController

<<<<<<< Upstream, based on branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
	public Integer getDiscounte() {
		return discount;
	}
=======
    public List<OrderItem> getOrderItems() {
        return orderItems;
    }
>>>>>>> c3f048b Added ProductController

<<<<<<< Upstream, based on branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
	public void setDiscounte(Integer discount) {
		this.discount = discount;
	}
=======
    public void setOrderItems(List<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }
>>>>>>> c3f048b Added ProductController

<<<<<<< Upstream, based on branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
	public Integer getTotalDiscountedPrice() {
		return totalDiscountedPrice;
	}
=======
    public LocalDateTime getOrderDate() {
        return orderDate;
    }
>>>>>>> c3f048b Added ProductController

<<<<<<< Upstream, based on branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
	public void setTotalDiscountedPrice(Integer totalDiscountedPrice) {
		this.totalDiscountedPrice = totalDiscountedPrice;
	}
=======
    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }
>>>>>>> c3f048b Added ProductController

<<<<<<< Upstream, based on branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
	public Long getId() {
		return id;
	}
=======
    public LocalDateTime getDeliveryDate() {
        return deliveryDate;
    }
>>>>>>> c3f048b Added ProductController

<<<<<<< Upstream, based on branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
	public void setId(Long id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public List<OrderItem> getOrderItems() {
		return orderItems;
	}

	public void setOrderItems(List<OrderItem> orderItems) {
		this.orderItems = orderItems;
	}

	public LocalDateTime getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(LocalDateTime orderDate) {
		this.orderDate = orderDate;
	}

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

	public OrderStatus getOrderStatus() {
		return orderStatus;
	}

	public void setOrderStatus(OrderStatus orderStatus) {
		this.orderStatus = orderStatus;
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

    // constructors, getters and setters
    
    
}
=======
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

    @Override
    public String toString() {
        return "Order [id=" + id +
                ", orderId=" + orderId +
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
                "]";
    }
}
>>>>>>> c3f048b Added ProductController
