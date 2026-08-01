//package com.estore.entity;
//import java.io.Serializable;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "payment")
//public class Payment implements Serializable {
//
//    private static final long serialVersionUID = 1L;
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer paymentId;
//
//    private Integer orderId;
//
//    private double amount;
//
//    private String paymentMode;
//
//    private String paymentStatus;
//
//    public Payment() {
//    }
//
//    public Integer getPaymentId() {
//        return paymentId;
//    }
//
//    public void setPaymentId(Integer paymentId) {
//        this.paymentId = paymentId;
//    }
//
//    public Integer getOrderId() {
//        return orderId;
//    }
//
//    public void setOrderId(Integer orderId) {
//        this.orderId = orderId;
//    }
//
//    public Double getAmount() {
//        return amount;
//    }
//
//    public void setAmount(Double amount) {
//        this.amount = amount;
//    }
//
//    public String getPaymentMode() {
//        return paymentMode;
//    }
//
//    public void setPaymentMode(String paymentMode) {
//        this.paymentMode = paymentMode;
//    }
//
//    public String getPaymentStatus() {
//        return paymentStatus;
//    }
//
//    public void setPaymentStatus(String paymentStatus) {
//        this.paymentStatus = paymentStatus;
//    }
//}
