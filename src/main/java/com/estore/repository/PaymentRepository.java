package com.estore.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.estore.entity.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Integer> {

    // Find payment by Payment ID
    Payment findByPaymentId(Integer paymentId);

    // Find payments by Order ID
    List<Payment> findByOrderId(Integer orderId);

    // Find payments by Payment Mode
    List<Payment> findByPaymentMode(String paymentMode);

    // Find payments by Payment Status
    List<Payment> findByPaymentStatus(String paymentStatus);

    // Find payments by Amount
    List<Payment> findByAmount(Double amount);

}