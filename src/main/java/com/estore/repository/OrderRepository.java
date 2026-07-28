package com.estore.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.estore.entity.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {

    // Find Order by Order ID
    Order findByOrderId(Integer orderId);

    // Find all Orders by Status
    List<Order> findByOrderStatus(String orderStatus);

    // Find all Orders by Total Amount
    List<Order> findByTotalAmount(Double totalAmount);

}