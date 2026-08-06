package com.estore.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.estore.enums.OrderStatus;
import com.estore.exception.OrderException;
import com.estore.request.CreateOrderRequest;
import com.estore.request.UpdateOrderRequest;
import com.estore.response.OrderResponse;
import com.estore.service.OrderService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Create Order
    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(
            @Valid @RequestBody CreateOrderRequest request)
            throws OrderException {

        OrderResponse response = orderService.createOrder(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get All Orders
    @GetMapping
    public ResponseEntity<List<OrderResponse>> getAllOrders() {

        List<OrderResponse> response = orderService.getAllOrders();

        return ResponseEntity.ok(response);
    }

    // Get Order By Id
    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getOrderById(
            @PathVariable Long id)
            throws OrderException {

        OrderResponse response = orderService.getOrderById(id);

        return ResponseEntity.ok(response);
    }

    // Update Order Status
    @PutMapping("/{id}")
    public ResponseEntity<OrderResponse> updateOrder(
            @PathVariable Long id,
            @Valid @RequestBody UpdateOrderRequest request)
            throws OrderException {

        OrderResponse response =
                orderService.updateOrder(id, request);

        return ResponseEntity.ok(response);
    }

    // Delete Order
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteOrder(
            @PathVariable Long id)
            throws OrderException {

        orderService.deleteOrder(id);

        return ResponseEntity.ok("Order deleted successfully");
    }

    // Find Order By Order Id
    @GetMapping("/order/{orderId}")
    public ResponseEntity<OrderResponse> findByOrderId(
            @PathVariable String orderId)
            throws OrderException {

        OrderResponse response =
                orderService.findByOrderId(orderId);

        return ResponseEntity.ok(response);
    }

    // Get Orders Of User
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<OrderResponse>> findByUser(
            @PathVariable Long userId)
            throws OrderException {

        List<OrderResponse> response =
                orderService.findByUser(userId);

        return ResponseEntity.ok(response);
    }

    // Get Orders By Status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<OrderResponse>> findByStatus(
            @PathVariable OrderStatus status) {

        List<OrderResponse> response =
                orderService.findByOrderStatus(status);

        return ResponseEntity.ok(response);
    }

    // User Order History
    @GetMapping("/history/{userId}")
    public ResponseEntity<List<OrderResponse>> orderHistory(
            @PathVariable Long userId)
            throws OrderException {

        List<OrderResponse> response =
                orderService.findOrderHistory(userId);

        return ResponseEntity.ok(response);
    }
}