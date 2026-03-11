package com.example.user_service.serviceImpl;

import com.example.user_service.FeignClient.OrderClient;
import com.example.user_service.dto.OrderResponse;
import com.example.user_service.dto.UserWithOrdersResponse;
import com.example.user_service.entity.User;
import com.example.user_service.exception.ResourceNotFoundException;
import com.example.user_service.repository.UserRepository;
import com.example.user_service.service.UserService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final OrderClient orderClient;

    public UserServiceImpl(OrderClient orderClient, UserRepository userRepository) {
        this.orderClient = orderClient;
        this.userRepository = userRepository;
    }

    // ---------------- BASIC CRUD ----------------

    @Override
    public User addUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User findByID(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id: " + id));
    }

    // ---------------- RESILIENT ORDER CALL ----------------
    @Retry(name = "orderServiceRetry")
    @CircuitBreaker(
            name = "orderServiceCB",
            fallbackMethod = "getOrdersFallback"
    )
    public List<OrderResponse> fetchOrders(Long userId) {
        return orderClient.getOrdersByUserId(userId);
    }

    // 🔁 Fallback method
    public List<OrderResponse> getOrdersFallback(Long userId, Throwable ex) {
        System.out.println("⚠️ Order Service DOWN. Returning empty orders.");
        return List.of();
    }

    // ---------------- AGGREGATION ----------------

    @Override
    public UserWithOrdersResponse getUserWithOrders(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id: " + id));

        // ✅ ALWAYS go through circuit breaker method
        List<OrderResponse> orders = fetchOrders(id);

        return new UserWithOrdersResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                orders
        );
    }
}
