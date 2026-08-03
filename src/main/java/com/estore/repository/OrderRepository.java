package com.estore.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.estore.entity.Order;
import com.estore.entity.User;
import com.estore.user.domain.OrderStatus;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    Optional<Order> findByOrderId(String orderId);

    List<Order> findByUser(User user);

    List<Order> findByOrderStatus(OrderStatus orderStatus);

    List<Order> findByUserOrderByCreatedAtDesc(User user);
}