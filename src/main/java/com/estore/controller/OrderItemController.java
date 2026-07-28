package com.estore.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import com.estore.entity.OrderItem;
import com.estore.service.OrderItemService;


@RestController
@RequestMapping("/orderitem")
public class OrderItemController {

    @Autowired
    private OrderItemService orderItemService;

    // Save Order Item
    @PostMapping("/save")
    public OrderItem saveOrderItem(@RequestBody OrderItem orderItem) {
        return orderItemService.saveOrderItem(orderItem);
    }

    // Get All Order Items
    @GetMapping("/all")
    public Iterable<OrderItem> getAllOrderItems() {
        return orderItemService.getAllOrderItems();
    }

    // Get Order Item By ID
    @GetMapping("/{id}")
    public OrderItem getOrderItem(@PathVariable Integer id) {
        return orderItemService.getOrderItemById(id);
    }

    // Delete Order Item
    @DeleteMapping("/delete/{id}")
    public String deleteOrderItem(@PathVariable Integer id) {
        orderItemService.deleteOrderItem(id);
        return "Order Item Deleted Successfully";
    }
}