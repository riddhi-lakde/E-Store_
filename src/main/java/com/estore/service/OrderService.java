package com.estore.service;

import java.util.Optional;

import com.estore.entity.Order;

public interface OrderService {

    // Save Order
    Order saveOrder(Order order);

    // Get All Orders
    Iterable<Order> getAllOrders();

    // Get Order By Id
    Optional<Order> getOrderById(Long id);

    // Update Order
    Order updateOrder(Order order);

    // Delete Order
    void deleteOrder(Long id);
}