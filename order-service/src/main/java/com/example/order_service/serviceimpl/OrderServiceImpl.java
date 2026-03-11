package com.example.order_service.serviceimpl;

import com.example.order_service.entity.Order;
import com.example.order_service.repository.OrderRepository;
import com.example.order_service.service.OrderService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private OrderRepository orderRepository;
    private OrderEventProducer orderEventProducer;
    public OrderServiceImpl(OrderRepository orderRepository,OrderEventProducer orderEventProducer) {
        this.orderRepository = orderRepository;
        this.orderEventProducer = orderEventProducer;
    }


    @Override
    public Order createOrder(Order order) {
        Order savedOrder = orderRepository.save(order);

        orderEventProducer.sendOrderCreatedEvent(savedOrder.getId());

        return savedOrder;
    }


    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Order findOrderById(Long id) {
        return orderRepository.findById(id).orElse(null);
    }


    public List<Order> findOrderByUserId(Long id) {
        return orderRepository.findByUserId(id);
    }
}
