package com.example.order_service.service;

import com.example.order_service.entity.Order;

import java.util.List;

public interface OrderService {
    Order createOrder(Order order);

    List<Order> getAllOrders();

    Order findOrderById(Long id);

    List<Order> findOrderByUserId(Long id);
}

