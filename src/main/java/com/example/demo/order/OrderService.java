package com.example.demo.order;

import com.example.demo.order.pojo.CreateOrderRequest;

import java.util.List;

public interface OrderService {

    List<Order> getAllOrders(Long userId);

    Order getOrderById(Long userId, Long orderId);

    Order createOrder(Long userId, CreateOrderRequest request);

    Order updateOrder(Long userId, Long orderId, OrderStatus orderStatus);

    void deleteOrder(Long userId, Long orderId);
}