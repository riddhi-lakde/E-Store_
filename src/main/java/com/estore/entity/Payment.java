<<<<<<< Upstream, based on branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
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
=======
package com.estore.entity;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "payment")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer paymentId;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;

    private double amount;

    private String paymentMode;

    private String paymentStatus;

    public Payment() {
    }

    public Payment(Order order, double amount, String paymentMode, String paymentStatus) {
        this.order = order;
        this.amount = amount;
        this.paymentMode = paymentMode;
        this.paymentStatus = paymentStatus;
    }

    public Integer getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Integer paymentId) {
        this.paymentId = paymentId;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    @Override
    public int hashCode() {
        return Objects.hash(paymentId, order, amount, paymentMode, paymentStatus);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (!(obj instanceof Payment))
            return false;

        Payment other = (Payment) obj;

        return Objects.equals(paymentId, other.paymentId)
                && Objects.equals(order, other.order)
                && Double.compare(amount, other.amount) == 0
                && Objects.equals(paymentMode, other.paymentMode)
                && Objects.equals(paymentStatus, other.paymentStatus);
    }

    @Override
    public String toString() {
        return "Payment [paymentId=" + paymentId
                + ", order=" + (order != null ? order.getOrderId() : null)
                + ", amount=" + amount
                + ", paymentMode=" + paymentMode
                + ", paymentStatus=" + paymentStatus + "]";
    }
}
>>>>>>> c3f048b Added ProductController
