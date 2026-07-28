package com.estore.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.estore.entity.OrderItem;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Integer> {

    // Find by Order Item ID
    OrderItem findByOrderItemId(Integer orderItemId);

    // Find all items by Order ID
    List<OrderItem> findByOrderId(Integer orderId);

    // Find all items by Product ID
    List<OrderItem> findByProductId(Integer productId);

}