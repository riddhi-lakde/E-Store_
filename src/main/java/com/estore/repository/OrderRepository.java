package com.estore.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.estore.entity.Order;
import com.estore.user.domain.OrderStatus;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Find Order by Order ID
    Order findByOrderId(String orderId);

    // Find all Orders by Status
    List<Order> findByOrderStatus(OrderStatus orderStatus);

    // Find all Orders by Total Amount
    List<Order> findByTotalAmount(double totalAmount);

}