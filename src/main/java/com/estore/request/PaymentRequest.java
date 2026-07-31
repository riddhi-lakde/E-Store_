package com.estore.request;

public class PaymentRequest {

    private Integer orderId;
    private Double amount;
    private String paymentMethod;
    private String transactionId;

    public PaymentRequest() {
    }

    public PaymentRequest(Integer orderId, Double amount,
                          String paymentMethod, String transactionId) {
        this.orderId = orderId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.transactionId = transactionId;
    }

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    @Override
    public String toString() {
        return "PaymentRequest [orderId=" + orderId
                + ", amount=" + amount
                + ", paymentMethod=" + paymentMethod
                + ", transactionId=" + transactionId + "]";
    }
}