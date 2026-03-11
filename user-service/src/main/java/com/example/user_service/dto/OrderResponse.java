package com.example.user_service.dto;

public class OrderResponse {

    private Long id;
    private String product;
    private Double price;
    private Long userId;

    public OrderResponse() {}

    public Long getId() {
        return id;
    }

    public String getProduct() {
        return product;
    }

    public Double getPrice() {
        return price;
    }

    public Long getUserId() {
        return userId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
