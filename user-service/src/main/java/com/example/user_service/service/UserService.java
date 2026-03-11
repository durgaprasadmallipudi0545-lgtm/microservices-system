package com.example.user_service.service;

import com.example.user_service.dto.UserWithOrdersResponse;
import com.example.user_service.entity.User;

import java.util.List;


public interface UserService {

    public User addUser(User user);

    List<User> findAllUsers();

    User findByID(Long id);

    UserWithOrdersResponse getUserWithOrders(Long id);
}
