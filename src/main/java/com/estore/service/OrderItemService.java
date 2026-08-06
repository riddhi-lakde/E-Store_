package com.estore.service;

import java.util.List;

import com.estore.request.CreateOrderItemRequest;
import com.estore.request.UpdateOrderItemRequest;
import com.estore.response.OrderItemResponse;

public interface OrderItemService {

    /**
     * Create Order Item
     */
    OrderItemResponse createOrderItem(CreateOrderItemRequest request);

    /**
     * Get All Order Items
     */
    List<OrderItemResponse> getAllOrderItems();

    /**
     * Get Order Item By Id
     */
    OrderItemResponse getOrderItemById(Long id);

    /**
     * Update Order Item
     */
    OrderItemResponse updateOrderItem(Long id,
                                      UpdateOrderItemRequest request);

    /**
     * Delete Order Item
     */
    void deleteOrderItem(Long id);

    /**
     * Get Order Items Of Particular Order
     */
    List<OrderItemResponse> getOrderItemsByOrder(Long orderId);

    /**
     * Get Order Items Of Particular Product
     */
    List<OrderItemResponse> getOrderItemsByProduct(Long productId);

}