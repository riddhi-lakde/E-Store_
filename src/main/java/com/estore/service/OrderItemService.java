package com.estore.service;

import com.estore.entity.OrderItem;

public interface OrderItemService {

    // Save Order Item
    OrderItem saveOrderItem(OrderItem orderItem);

    // Get All Order Items
    Iterable<OrderItem> getAllOrderItems();

    // Get Order Item By Id
    OrderItem getOrderItemById(Integer id);

    // Delete Order Item
    void deleteOrderItem(Integer id);
}