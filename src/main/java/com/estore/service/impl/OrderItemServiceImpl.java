package com.estore.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.estore.entity.Order;
import com.estore.entity.OrderItem;
import com.estore.entity.Product;
import com.estore.entity.User;
import com.estore.exception.ResourceNotFoundException;
import com.estore.mapper.OrderItemMapper;
import com.estore.repository.OrderItemRepository;
import com.estore.repository.OrderRepository;
import com.estore.repository.ProductRepository;
import com.estore.repository.UserRepository;
import com.estore.request.CreateOrderItemRequest;
import com.estore.request.UpdateOrderItemRequest;
import com.estore.response.OrderItemResponse;
import com.estore.service.OrderItemService;

@Service
public class OrderItemServiceImpl implements OrderItemService {

    private final OrderItemRepository orderItemRepository;
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final OrderItemMapper orderItemMapper;

    public OrderItemServiceImpl(OrderItemRepository orderItemRepository,
                                OrderRepository orderRepository,
                                ProductRepository productRepository,
                                UserRepository userRepository,
                                OrderItemMapper orderItemMapper) {

        this.orderItemRepository = orderItemRepository;
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.orderItemMapper = orderItemMapper;
    }
    @Override
    public OrderItemResponse createOrderItem(CreateOrderItemRequest request) {

        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Order not found with id : "
                                        + request.getOrderId()));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product not found with id : "
                                        + request.getProductId()));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id : "
                                        + request.getUserId()));

        OrderItem orderItem = new OrderItem();

        orderItem.setOrder(order);

        orderItem.setProduct(product);

        orderItem.setUser(user);

        orderItem.setSize(request.getSize());

        orderItem.setQuantity(request.getQuantity());

        orderItem.setPrice(request.getPrice());

        orderItem.setDiscountedPrice(
                request.getDiscountedPrice());

        orderItem.setDeliveryDate(
                request.getDeliveryDate());

        OrderItem savedItem =
                orderItemRepository.save(orderItem);

        return orderItemMapper.toResponse(savedItem);

    }
    @Override
    public List<OrderItemResponse> getAllOrderItems() {

        return orderItemRepository.findAll()
                .stream()
                .map(orderItemMapper::toResponse)
                .toList();

    }    @Override
    public OrderItemResponse getOrderItemById(Long id) {

        OrderItem item = orderItemRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Order Item not found with id : "
                                        + id));

        return orderItemMapper.toResponse(item);

    }@Override
    public OrderItemResponse updateOrderItem(Long id,
            UpdateOrderItemRequest request) {

        OrderItem orderItem = orderItemRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Order Item not found with id : " + id));

        orderItem.setSize(request.getSize());

        orderItem.setQuantity(request.getQuantity());

        orderItem.setPrice(request.getPrice());

        orderItem.setDiscountedPrice(request.getDiscountedPrice());

        orderItem.setDeliveryDate(request.getDeliveryDate());

        OrderItem updatedOrderItem =
                orderItemRepository.save(orderItem);

        return orderItemMapper.toResponse(updatedOrderItem);

    }@Override
    public void deleteOrderItem(Long id) {

        OrderItem orderItem = orderItemRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Order Item not found with id : " + id));

        orderItemRepository.delete(orderItem);

    }@Override
    public List<OrderItemResponse> getOrderItemsByOrder(Long orderId) {

        List<OrderItem> orderItems =
                orderItemRepository.findByOrder_Id(orderId);

        return orderItems.stream()
                .map(orderItemMapper::toResponse)
                .toList();

    }@Override
    public List<OrderItemResponse> getOrderItemsByProduct(Long productId) {

        List<OrderItem> orderItems =
                orderItemRepository.findByProduct_Id(productId);

        return orderItems.stream()
                .map(orderItemMapper::toResponse)
                .toList();

    }
}