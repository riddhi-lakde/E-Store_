package com.estore.service;

import java.util.List;

import com.estore.enums.OrderStatus;
import com.estore.request.CreateOrderRequest;
import com.estore.request.UpdateOrderRequest;
import com.estore.response.OrderResponse;

public interface OrderService {

    // Create Order
    OrderResponse createOrder(CreateOrderRequest request);

    // Get All Orders
    List<OrderResponse> getAllOrders();

    // Get Order By Database Id
    OrderResponse getOrderById(Long id);

    // Update Order Status
    OrderResponse updateOrder(Long id, UpdateOrderRequest request);

    // Delete Order
    void deleteOrder(Long id);

    // Find Order By Order Number
    OrderResponse findByOrderId(String orderId);

    // Find Orders Of User
    List<OrderResponse> findByUser(Long userId);

    // Find Orders By Status
    List<OrderResponse> findByOrderStatus(OrderStatus status);

    // Order History
    List<OrderResponse> findOrderHistory(Long userId);

}