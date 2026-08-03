package com.estore.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.estore.entity.Order;
import com.estore.entity.User;
import com.estore.service.OrderService;
import com.estore.user.domain.OrderStatus;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public Order saveOrder(@RequestBody Order order) {
        return orderService.saveOrder(order);
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {

        Optional<Order> order = orderService.getOrderById(id);

        return order.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Order> updateOrder(@PathVariable Long id,
                                             @RequestBody Order order) {

        Order updatedOrder = orderService.updateOrder(id, order);

        return ResponseEntity.ok(updatedOrder);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteOrder(@PathVariable Long id) {

        orderService.deleteOrder(id);

        return ResponseEntity.ok("Order deleted successfully");
    }

    @GetMapping("/orderId/{orderId}")
    public ResponseEntity<Order> findByOrderId(@PathVariable String orderId) {

        Optional<Order> order = orderService.findByOrderId(orderId);

        return order.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/user")
    public List<Order> findByUser(@RequestBody User user) {
        return orderService.findByUser(user);
    }

    @GetMapping("/status/{status}")
    public List<Order> findByOrderStatus(@PathVariable OrderStatus status) {
        return orderService.findByOrderStatus(status);
    }

    @PostMapping("/history")
    public List<Order> findByUserOrderByCreatedAtDesc(@RequestBody User user) {
        return orderService.findByUserOrderByCreatedAtDesc(user);
    }
}