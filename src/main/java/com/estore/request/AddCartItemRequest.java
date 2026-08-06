package com.estore.request;

public class AddCartItemRequest {

    private Long cartId;

    private Long productId;

    private Integer quantity;

    private String size;

    public AddCartItemRequest() {
    }

    public AddCartItemRequest(Long cartId, Long productId,
            Integer quantity, String size) {

        this.cartId = cartId;
        this.productId = productId;
        this.quantity = quantity;
        this.size = size;
    }

    public Long getCartId() {
        return cartId;
    }

    public void setCartId(Long cartId) {
        this.cartId = cartId;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }
}