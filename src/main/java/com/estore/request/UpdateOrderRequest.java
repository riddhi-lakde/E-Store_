package com.estore.request;

import com.estore.enums.OrderStatus;

import jakarta.validation.constraints.NotNull;

public class UpdateOrderRequest {

    @NotNull(message = "Order Status is required")
    private OrderStatus orderStatus;

    public UpdateOrderRequest() {
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

}