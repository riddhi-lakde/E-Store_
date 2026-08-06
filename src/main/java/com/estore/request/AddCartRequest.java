package com.estore.request;

public class AddCartRequest {

    private Long userId;

    public AddCartRequest() {
    }

    public AddCartRequest(Long userId) {
        this.userId = userId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}