package com.estore.service;

import java.util.Optional;


import com.estore.entity.Payment;

public interface PaymentService {

    // Save Payment
    Payment savePayment(Payment payment);

    // Get All Payments
    Iterable<Payment> getAllPayments();

    // Get Payment By Id
    Optional<Payment> getPaymentById(Integer id);

    // Update Payment
    Payment updatePayment(Payment payment);

    // Delete Payment
    String deletePayment(Integer id);
}