package com.example.user_service.dto;

import java.util.List;

public class UserWithOrdersResponse {

    private Long id;
    private String name;
    private String email;
    private List<OrderResponse> orders;

    public UserWithOrdersResponse() {}

    public UserWithOrdersResponse(Long id, String name, String email, List<OrderResponse> orders) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.orders = orders;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public List<OrderResponse> getOrders() {
        return orders;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setOrders(List<OrderResponse> orders) {
        this.orders = orders;
    }
}
