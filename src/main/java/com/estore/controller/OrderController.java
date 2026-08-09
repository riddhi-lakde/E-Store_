package com.estore.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.estore.enums.OrderStatus;
import com.estore.request.CreateOrderRequest;
import com.estore.request.PaymentUpdateRequest;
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

    // =====================================================
    // CREATE ORDER
    // =====================================================

    @PostMapping
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<OrderResponse> createOrder(
            Authentication authentication,
            @Valid @RequestBody CreateOrderRequest request) {

        String email = authentication.getName();

        OrderResponse response =
                orderService.createOrder(
                        email,
                        request.getAddressId());

        return new ResponseEntity<>(
                response,
                HttpStatus.CREATED);
    }

    // =====================================================
    // GET ALL ORDERS
    // =====================================================

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<OrderResponse>> getAllOrders() {

        return ResponseEntity.ok(
                orderService.getAllOrders());
    }

    // =====================================================
    // GET ORDER BY ID
    // =====================================================

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
    public ResponseEntity<OrderResponse> getOrderById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                orderService.getOrderById(id));
    }

    // =====================================================
    // UPDATE ORDER
    // =====================================================

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<OrderResponse> updateOrder(
            @PathVariable Long id,
            @Valid @RequestBody UpdateOrderRequest request) {

        return ResponseEntity.ok(
                orderService.updateOrder(id, request));
    }

    // =====================================================
    // DELETE ORDER
    // =====================================================

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteOrder(
            @PathVariable Long id) {

        orderService.deleteOrder(id);

        return ResponseEntity.ok(
                "Order deleted successfully");
    }

    // =====================================================
    // FIND ORDER BY ORDER ID
    // =====================================================

    @GetMapping("/order/{orderId}")
    public ResponseEntity<OrderResponse> findByOrderId(
            @PathVariable String orderId) {

        return ResponseEntity.ok(
                orderService.findByOrderId(orderId));
    }

    // =====================================================
    // GET ORDERS OF USER
    // =====================================================

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<List<OrderResponse>> findByUser(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                orderService.findByUser(userId));
    }

    // =====================================================
    // GET ORDERS BY STATUS
    // =====================================================

    @GetMapping("/status/{status}")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<List<OrderResponse>> findByStatus(
            @PathVariable OrderStatus status) {

        return ResponseEntity.ok(
                orderService.findByOrderStatus(status));
    }

    // =====================================================
    // ORDER HISTORY
    // =====================================================

    @GetMapping("/history/{userId}")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<List<OrderResponse>> orderHistory(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                orderService.findOrderHistory(userId));
    }

    // =====================================================
    // MARK PAYMENT SUCCESS
    // =====================================================

    @PutMapping("/{id}/payment")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<OrderResponse> markPaymentSuccess(
            Authentication authentication,
            @PathVariable Long id,
            @RequestBody PaymentUpdateRequest request) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                orderService.markPaymentSuccess(
                        id,
                        email,
                        request.getRazorpayOrderId(),
                        request.getRazorpayPaymentId(),
                        request.getPaymentMethod()
                )
        );
    }
}