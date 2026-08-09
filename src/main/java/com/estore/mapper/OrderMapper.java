package com.estore.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.estore.entity.Order;
import com.estore.entity.OrderItem;
import com.estore.response.OrderItemResponse;
import com.estore.response.OrderResponse;

@Component
public class OrderMapper {

    public OrderResponse toResponse(Order order) {

        if (order == null) {
            return null;
        }

        OrderResponse response = new OrderResponse();

        response.setId(order.getId());

        response.setOrderId(order.getOrderId());

        if (order.getUser() != null) {

            response.setUserId(order.getUser().getId());

            response.setCustomerName(
                    order.getUser().getFirstName()
                            + " "
                            + order.getUser().getLastName());
        }

        if (order.getShippingAddress() != null) {

            response.setAddressId(
                    order.getShippingAddress().getAddressId());
        }

        response.setTotalAmount(order.getTotalAmount());

        response.setTotalDiscountedPrice(
                order.getTotalDiscountedPrice());

        response.setDiscount(order.getDiscount());

        response.setTotalItems(order.getTotalItem());

        response.setOrderStatus(order.getOrderStatus());

        response.setOrderDate(order.getOrderDate());

        response.setDeliveryDate(order.getDeliveryDate());

        response.setCreatedAt(order.getCreatedAt());

        // Map Order Items
        List<OrderItemResponse> items = order.getOrderItems()
                .stream()
                .map(this::mapOrderItem)
                .toList();

        response.setOrderItems(items);

        return response;
    }

    private OrderItemResponse mapOrderItem(OrderItem item) {

        OrderItemResponse response = new OrderItemResponse();

        response.setOrderItemId(item.getOrderItemId());

        if (item.getProduct() != null) {

            response.setProductId(item.getProduct().getId());

            response.setProductName(item.getProduct().getTitle());

            response.setImageUrl(item.getProduct().getImageUrl());
        }

        response.setSize(item.getSize());

        response.setQuantity(item.getQuantity());

        response.setPrice(item.getPrice());

        response.setDiscountedPrice(item.getDiscountedPrice());

        return response;
    }
}