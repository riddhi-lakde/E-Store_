//package com.estore.service.impl;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.estore.entity.Payment;
//import com.estore.repository.PaymentRepository;
//import com.estore.service.PaymentService;
//
//@Service
//public class PaymentServiceImpl implements PaymentService {
//
//    @Autowired
//    private PaymentRepository paymentRepository;
//
//    // Save Payment
//    @Override
//    public Payment savePayment(Payment payment) {
//        return paymentRepository.save(payment);
//    }
//
//    // Get All Payments
//    @Override
//    public Iterable<Payment> getAllPayments() {
//        return paymentRepository.findAll();
//    }
//
//    // Get Payment By ID
//    @Override
//    public Payment getPaymentById(Integer id) {
//        return paymentRepository.findById(id).orElse(null);
//    }
//
//    // Delete Payment
//    @Override
//    public void deletePayment(Integer id) {
//        paymentRepository.deleteById(id);
//    }
//}