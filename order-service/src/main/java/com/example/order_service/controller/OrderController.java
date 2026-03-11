package com.example.order_service.controller;

import com.example.order_service.entity.Order;
import com.example.order_service.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.env.Environment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    Environment environment;

//Constructor Injection
    private OrderService orderService;

    public  OrderController(OrderService orderService) {
        this.orderService=orderService;
    }

    @PostMapping("/createOrder")
    public Order createOrder(@RequestBody Order order){

        return orderService.createOrder(order);

    }

    @GetMapping("/getAllOrders")
    public List<Order> getAllOrders(){

        log.info("The Order Service is running on port: {}",
                environment.getProperty("local.server.port"));
        return orderService.getAllOrders();
    }

    @GetMapping("findById/{id}")
    public Order getOrderById(@PathVariable Long id){


        return orderService.findOrderById(id);

    }

    @GetMapping("findByUserId/{id}")
    public List<Order> getOrderByUserId(@PathVariable Long id){

        return orderService.findOrderByUserId(id);

    }







}
