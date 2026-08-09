package com.estore.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.estore.request.CreateOrderItemRequest;
import com.estore.request.UpdateOrderItemRequest;
import com.estore.response.OrderItemResponse;
import com.estore.service.OrderItemService;

@RestController
@RequestMapping("/api/order-items")
public class OrderItemController {

    private final OrderItemService orderItemService;

    public OrderItemController(OrderItemService orderItemService) {
        this.orderItemService = orderItemService;
    }
    @PreAuthorize("hasRole('CUSTOMER')")
    @PostMapping
    public ResponseEntity<OrderItemResponse> createOrderItem(
            @Valid @RequestBody CreateOrderItemRequest request) {

        return new ResponseEntity<>(
                orderItemService.createOrderItem(request),
                HttpStatus.CREATED);
    }
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<OrderItemResponse>> getAllOrderItems() {

        return ResponseEntity.ok(
                orderItemService.getAllOrderItems());
    }
    @PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
    @GetMapping("/{id}")
    public ResponseEntity<OrderItemResponse> getOrderItemById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                orderItemService.getOrderItemById(id));
    }
    @PreAuthorize("hasRole('CUSTOMER')")
    @PutMapping("/{id}")
    public ResponseEntity<OrderItemResponse> updateOrderItem(
            @PathVariable Long id,
            @Valid @RequestBody UpdateOrderItemRequest request) {

        return ResponseEntity.ok(
                orderItemService.updateOrderItem(id, request));
    }
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteOrderItem(
            @PathVariable Long id) {

        orderItemService.deleteOrderItem(id);

        return ResponseEntity.ok(
                "Order Item Deleted Successfully");
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<OrderItemResponse>>
    getOrderItemsByOrder(@PathVariable Long orderId){

        return ResponseEntity.ok(
                orderItemService.getOrderItemsByOrder(orderId));
    }
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/product/{productId}")
    public ResponseEntity<List<OrderItemResponse>>
    getOrderItemsByProduct(@PathVariable Long productId){

        return ResponseEntity.ok(
                orderItemService.getOrderItemsByProduct(productId));
    }

}