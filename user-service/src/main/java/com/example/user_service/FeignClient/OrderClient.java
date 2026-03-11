package com.example.user_service.FeignClient;

import com.example.user_service.dto.OrderResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "order-service")
public interface OrderClient {

    @GetMapping("/orders/findByUserId/{userId}")
    List<OrderResponse> getOrdersByUserId(@PathVariable("userId") Long userId);
}

