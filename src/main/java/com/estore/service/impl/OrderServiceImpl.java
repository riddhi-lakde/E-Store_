package com.estore.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.estore.entity.Order;
import com.estore.entity.User;
import com.estore.repository.OrderRepository;
import com.estore.service.OrderService;
import com.estore.user.domain.OrderStatus;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    public OrderServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public Order saveOrder(Order order) {
        return orderRepository.save(order);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    @Override
    public Order updateOrder(Long id, Order order) {

        Order existingOrder = orderRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Order not found with id : " + id));

        existingOrder.setOrderId(order.getOrderId());
        existingOrder.setUser(order.getUser());
        existingOrder.setOrderItems(order.getOrderItems());
        existingOrder.setOrderDate(order.getOrderDate());
        existingOrder.setDeliveryDate(order.getDeliveryDate());
        existingOrder.setShippingAddress(order.getShippingAddress());
        existingOrder.setTotalAmount(order.getTotalAmount());
        existingOrder.setTotalDiscountedPrice(order.getTotalDiscountedPrice());
        existingOrder.setDiscount(order.getDiscount());
        existingOrder.setOrderStatus(order.getOrderStatus());
        existingOrder.setTotalItem(order.getTotalItem());
        existingOrder.setCreatedAt(order.getCreatedAt());

        return orderRepository.save(existingOrder);
    }

    @Override
    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }

    @Override
    public Optional<Order> findByOrderId(String orderId) {
        return orderRepository.findByOrderId(orderId);
    }

    @Override
    public List<Order> findByUser(User user) {
        return orderRepository.findByUser(user);
    }

    @Override
    public List<Order> findByOrderStatus(OrderStatus orderStatus) {
        return orderRepository.findByOrderStatus(orderStatus);
    }

    @Override
    public List<Order> findByUserOrderByCreatedAtDesc(User user) {
        return orderRepository.findByUserOrderByCreatedAtDesc(user);
    }
}