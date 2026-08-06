package com.estore.mapper;

import org.springframework.stereotype.Component;

import com.estore.entity.OrderItem;
import com.estore.response.OrderItemResponse;

@Component
public class OrderItemMapper {

    public OrderItemResponse toResponse(OrderItem item) {

        OrderItemResponse response = new OrderItemResponse();

        response.setOrderItemId(item.getOrderItemId());

        if(item.getOrder()!=null)
            response.setOrderId(item.getOrder().getId());

        if(item.getProduct()!=null){

            response.setProductId(item.getProduct().getId());

            response.setProductName(item.getProduct().getTitle());

        }

        if(item.getUser()!=null)
            response.setUserId(item.getUser().getId());

        response.setSize(item.getSize());

        response.setQuantity(item.getQuantity());

        response.setPrice(item.getPrice());

        response.setDiscountedPrice(item.getDiscountedPrice());

        response.setDeliveryDate(item.getDeliveryDate());

        return response;

    }

}