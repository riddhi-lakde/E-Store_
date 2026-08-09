package com.estore.service;

import java.util.List;

import com.estore.enums.OrderStatus;
import com.estore.request.UpdateOrderRequest;
import com.estore.response.OrderResponse;

public interface OrderService {

    OrderResponse createOrder(
            String email,
            Long addressId
    );

    List<OrderResponse> getAllOrders();

    OrderResponse getOrderById(
            Long id
    );

    OrderResponse updateOrder(
            Long id,
            UpdateOrderRequest request
    );

    void deleteOrder(
            Long id
    );

    OrderResponse findByOrderId(
            String orderId
    );

    List<OrderResponse> findByUser(
            Long userId
    );

    List<OrderResponse> findByOrderStatus(
            OrderStatus status
    );

    List<OrderResponse> findOrderHistory(
            Long userId
    );

    OrderResponse markPaymentSuccess(
            Long orderId,
            String email,
            String razorpayOrderId,
            String razorpayPaymentId,
            String paymentMethod
    );
}