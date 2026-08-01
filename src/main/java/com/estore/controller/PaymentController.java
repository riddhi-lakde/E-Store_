//package com.estore.controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import com.estore.entity.Payment;
//import com.estore.service.PaymentService;
//
//@RestController
//@RequestMapping("/payment")
//public class PaymentController {
//
//    @Autowired
//    private PaymentService paymentService;
//
//    // Save Payment
//    @PostMapping("/save")
//    public Payment savePayment(@RequestBody Payment payment) {
//        return paymentService.savePayment(payment);
//    }
//
//    // Get All Payments
//    @GetMapping("/all")
//    public Iterable<Payment> getAllPayments() {
//        return paymentService.getAllPayments();
//    }
//
//    // Get Payment By ID
//    @GetMapping("/{id}")
//    public Payment getPayment(@PathVariable Integer id) {
//        return paymentService.getPaymentById(id);
//    }
//
//    // Delete Payment
//    @DeleteMapping("/delete/{id}")
//    public String deletePayment(@PathVariable Integer id) {
//        paymentService.deletePayment(id);
//        return "Payment Deleted Successfully";
//    }
//}