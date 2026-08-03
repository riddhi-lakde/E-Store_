package com.estore.service;

import java.util.List;
import java.util.Optional;

import com.estore.entity.Order;
import com.estore.entity.User;
import com.estore.user.domain.OrderStatus;

public interface OrderService {

    Order saveOrder(Order order);

    List<Order> getAllOrders();

    Optional<Order> getOrderById(Long id);

    Order updateOrder(Long id, Order order);

    void deleteOrder(Long id);

    Optional<Order> findByOrderId(String orderId);

    List<Order> findByUser(User user);

    List<Order> findByOrderStatus(OrderStatus orderStatus);

    List<Order> findByUserOrderByCreatedAtDesc(User user);
}