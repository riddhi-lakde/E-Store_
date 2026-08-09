
package com.estore.service.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.estore.entity.Address;
import com.estore.entity.Cart;
import com.estore.entity.CartItem;
import com.estore.entity.Order;
import com.estore.entity.OrderItem;
import com.estore.entity.User;
import com.estore.enums.OrderStatus;
import com.estore.exception.OrderException;
import com.estore.mapper.OrderMapper;
import com.estore.repository.AddressRepository;
import com.estore.repository.CartRepository;
import com.estore.repository.OrderRepository;
import com.estore.repository.UserRepository;
import com.estore.request.UpdateOrderRequest;
import com.estore.response.OrderResponse;
import com.estore.service.OrderService;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    private final AddressRepository addressRepository;
    private final OrderMapper orderMapper;

    public OrderServiceImpl(
            OrderRepository orderRepository,
            UserRepository userRepository,
            AddressRepository addressRepository,
            CartRepository cartRepository,
            OrderMapper orderMapper) {

        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.addressRepository = addressRepository;
        this.cartRepository = cartRepository;
        this.orderMapper = orderMapper;
    }

    // =====================================================
    // CREATE ORDER
    // =====================================================

    @Override
    public OrderResponse createOrder(
            String email,
            Long addressId) {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            throw new OrderException("User not found");
        }

        Address address = addressRepository.findById(addressId)
                .orElseThrow(() ->
                        new OrderException("Address not found"));

        Cart cart = cartRepository.findByUser_Id(user.getId());

        if (cart == null) {
            throw new OrderException("Cart not found");
        }

        if (cart.getCartItems() == null ||
                cart.getCartItems().isEmpty()) {

            throw new OrderException("Cart is empty");
        }

        Order order = new Order();

        order.setUser(user);
        order.setShippingAddress(address);

        // Generate unique order ID
        order.setOrderId(
                UUID.randomUUID()
                        .toString()
                        .replace("-", "")
                        .substring(0, 10)
                        .toUpperCase()
        );

        order.setOrderDate(LocalDateTime.now());
        order.setCreatedAt(LocalDateTime.now());

        // Initial order status
        order.setOrderStatus(OrderStatus.PLACED);

        // Initial payment status
        order.setPaymentStatus("PENDING");

        double totalAmount = 0;

        int totalDiscountedPrice = 0;
        int totalDiscount = 0;
        int totalItems = 0;

        List<OrderItem> orderItems =
                new ArrayList<>();

        // =================================================
        // CART ITEMS -> ORDER ITEMS
        // =================================================

        for (CartItem cartItem : cart.getCartItems()) {

            OrderItem orderItem =
                    new OrderItem();

            orderItem.setOrder(order);

            orderItem.setUser(user);

            orderItem.setProduct(
                    cartItem.getProduct());

            orderItem.setQuantity(
                    cartItem.getQuantity());

            orderItem.setSize(
                    cartItem.getSize());

            orderItem.setPrice(
                    cartItem.getPrice());

            orderItem.setDiscountedPrice(
                    cartItem.getDiscountedPrice());

            orderItems.add(orderItem);

            // Calculate totals
            totalAmount +=
                    cartItem.getPrice()
                            * cartItem.getQuantity();

            totalDiscountedPrice +=
                    cartItem.getDiscountedPrice()
                            * cartItem.getQuantity();

            totalDiscount +=
                    (cartItem.getPrice()
                            - cartItem.getDiscountedPrice())
                            * cartItem.getQuantity();

            totalItems +=
                    cartItem.getQuantity();
        }

        order.setOrderItems(orderItems);

        order.setTotalAmount(totalAmount);

        order.setTotalDiscountedPrice(
                totalDiscountedPrice);

        order.setDiscount(totalDiscount);

        order.setTotalItem(totalItems);

        // =================================================
        // SAVE ORDER
        // =================================================

        Order savedOrder =
                orderRepository.save(order);

        // =================================================
        // CLEAR CART
        // =================================================

        cart.getCartItems().clear();

        cartRepository.save(cart);

        return orderMapper.toResponse(
                savedOrder);
    }

    // =====================================================
    // GET ALL ORDERS
    // =====================================================

    @Override
    public List<OrderResponse> getAllOrders() {

        return orderRepository.findAll()
                .stream()
                .map(orderMapper::toResponse)
                .toList();
    }

    // =====================================================
    // GET ORDER BY ID
    // =====================================================

    @Override
    public OrderResponse getOrderById(
            Long id) {

        Order order =
                orderRepository.findById(id)
                        .orElseThrow(() ->
                                new OrderException(
                                        "Order not found"));

        return orderMapper.toResponse(order);
    }

    // =====================================================
    // UPDATE ORDER
    // =====================================================

    @Override
    public OrderResponse updateOrder(
            Long id,
            UpdateOrderRequest request) {

        Order order =
                orderRepository.findById(id)
                        .orElseThrow(() ->
                                new OrderException(
                                        "Order not found"));

        order.setOrderStatus(
                request.getOrderStatus());

        // Set delivery date when delivered
        if (request.getOrderStatus()
                == OrderStatus.DELIVERED) {

            order.setDeliveryDate(
                    LocalDateTime.now());
        }

        Order updatedOrder =
                orderRepository.save(order);

        return orderMapper.toResponse(
                updatedOrder);
    }

    // =====================================================
    // DELETE ORDER
    // =====================================================

    @Override
    public void deleteOrder(
            Long id) {

        Order order =
                orderRepository.findById(id)
                        .orElseThrow(() ->
                                new OrderException(
                                        "Order not found"));

        orderRepository.delete(order);
    }

    // =====================================================
    // FIND BY ORDER ID
    // =====================================================

    @Override
    public OrderResponse findByOrderId(
            String orderId) {

        Order order =
                orderRepository.findByOrderId(orderId)
                        .orElseThrow(() ->
                                new OrderException(
                                        "Order not found"));

        return orderMapper.toResponse(order);
    }

    // =====================================================
    // FIND ORDERS BY USER
    // =====================================================

    @Override
    public List<OrderResponse> findByUser(
            Long userId) {

        User user =
                userRepository.findById(userId)
                        .orElseThrow(() ->
                                new OrderException(
                                        "User not found"));

        return orderRepository
                .findByUser(user)
                .stream()
                .map(orderMapper::toResponse)
                .toList();
    }

    // =====================================================
    // FIND ORDERS BY STATUS
    // =====================================================

    @Override
    public List<OrderResponse> findByOrderStatus(
            OrderStatus status) {

        return orderRepository
                .findByOrderStatus(status)
                .stream()
                .map(orderMapper::toResponse)
                .toList();
    }

    // =====================================================
    // ORDER HISTORY
    // =====================================================

    @Override
    public List<OrderResponse> findOrderHistory(
            Long userId) {

        User user =
                userRepository.findById(userId)
                        .orElseThrow(() ->
                                new OrderException(
                                        "User not found"));

        return orderRepository
                .findByUserOrderByCreatedAtDesc(user)
                .stream()
                .map(orderMapper::toResponse)
                .toList();
    }

    // =====================================================
    // MARK PAYMENT SUCCESS
    // =====================================================

    @Override
    public OrderResponse markPaymentSuccess(
            Long orderId,
            String email,
            String razorpayOrderId,
            String razorpayPaymentId,
            String paymentMethod) {

        // ---------------------------------------------
        // FIND USER
        // ---------------------------------------------

        User user =
                userRepository.findByEmail(email);

        if (user == null) {
            throw new OrderException(
                    "User not found");
        }

        // ---------------------------------------------
        // FIND ORDER
        // ---------------------------------------------

        Order order =
                orderRepository.findById(orderId)
                        .orElseThrow(() ->
                                new OrderException(
                                        "Order not found"));

        // ---------------------------------------------
        // SECURITY CHECK
        // ---------------------------------------------

        if (order.getUser() == null ||
                !order.getUser()
                        .getId()
                        .equals(user.getId())) {

            throw new OrderException(
                    "You are not authorized to update this order");
        }

        // ---------------------------------------------
        // SAVE PAYMENT INFORMATION
        // ---------------------------------------------

        order.setPaymentStatus("SUCCESS");

        order.setPaymentMethod(
                paymentMethod);

        order.setRazorpayOrderId(
                razorpayOrderId);

        order.setRazorpayPaymentId(
                razorpayPaymentId);

        // ---------------------------------------------
        // MARK ORDER AS CONFIRMED
        // ---------------------------------------------

        order.setOrderStatus(
                OrderStatus.CONFIRMED);

        // ---------------------------------------------
        // SAVE ORDER
        // ---------------------------------------------

        Order updatedOrder =
                orderRepository.save(order);

        return orderMapper.toResponse(
                updatedOrder);
    }
}
