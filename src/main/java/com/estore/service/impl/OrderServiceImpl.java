package com.estore.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.estore.entity.Address;
import com.estore.entity.Order;
import com.estore.entity.User;
import com.estore.enums.OrderStatus;
import com.estore.exception.OrderException;
import com.estore.mapper.OrderMapper;
import com.estore.repository.AddressRepository;
import com.estore.repository.OrderRepository;
import com.estore.repository.UserRepository;
import com.estore.request.CreateOrderRequest;
import com.estore.request.UpdateOrderRequest;
import com.estore.response.OrderResponse;
import com.estore.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final AddressRepository addressRepository;
    private final OrderMapper orderMapper;

    public OrderServiceImpl(OrderRepository orderRepository,
                            UserRepository userRepository,
                            AddressRepository addressRepository,
                            OrderMapper orderMapper) {

        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.addressRepository = addressRepository;
        this.orderMapper = orderMapper;
    }
    @Override
    public OrderResponse createOrder(CreateOrderRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new OrderException("User not found with id : "
                                + request.getUserId()));

        Address address = addressRepository.findById(request.getAddressId())
                .orElseThrow(() ->
                        new OrderException("Address not found with id : "
                                + request.getAddressId()));

        Order order = new Order();

        order.setUser(user);

        order.setShippingAddress(address);

        order.setOrderId(
                UUID.randomUUID()
                        .toString()
                        .replace("-", "")
                        .substring(0, 10)
                        .toUpperCase());

        order.setOrderDate(LocalDateTime.now());

        order.setCreatedAt(LocalDateTime.now());

        order.setOrderStatus(OrderStatus.PLACED);

        order.setTotalAmount(0.0);

        order.setDiscount(0);

        order.setTotalDiscountedPrice(0);

        order.setTotalItem(0);

        Order savedOrder = orderRepository.save(order);

        return orderMapper.toResponse(savedOrder);

    }
    @Override
    public List<OrderResponse> getAllOrders() {

        return orderRepository.findAll()
                .stream()
                .map(orderMapper::toResponse)
                .toList();

    }    @Override
    public OrderResponse getOrderById(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new OrderException(
                                "Order not found with id : " + id));

        return orderMapper.toResponse(order);

    }
    @Override
    public OrderResponse updateOrder(Long id, UpdateOrderRequest request) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new OrderException("Order not found with id : " + id));

        order.setOrderStatus(request.getOrderStatus());

        if (request.getOrderStatus() == OrderStatus.DELIVERED) {
            order.setDeliveryDate(LocalDateTime.now());
        }

        Order updatedOrder = orderRepository.save(order);

        return orderMapper.toResponse(updatedOrder);
    }
    @Override
    public void deleteOrder(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new OrderException("Order not found with id : " + id));

        orderRepository.delete(order);
    }
    @Override
    public OrderResponse findByOrderId(String orderId) {

        Order order = orderRepository.findByOrderId(orderId)
                .orElseThrow(() ->
                        new OrderException("Order not found with Order Id : " + orderId));

        return orderMapper.toResponse(order);
    }
    @Override
    public List<OrderResponse> findByUser(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new OrderException("User not found with id : " + userId));

        return orderRepository.findByUser(user)
                .stream()
                .map(orderMapper::toResponse)
                .toList();
    }
    @Override
    public List<OrderResponse> findByOrderStatus(OrderStatus status) {

        return orderRepository.findByOrderStatus(status)
                .stream()
                .map(orderMapper::toResponse)
                .toList();
    }
    @Override
    public List<OrderResponse> findOrderHistory(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new OrderException("User not found with id : " + userId));

        return orderRepository.findByUserOrderByCreatedAtDesc(user)
                .stream()
                .map(orderMapper::toResponse)
                .toList();
    }
}