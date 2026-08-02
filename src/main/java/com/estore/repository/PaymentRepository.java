//package com.estore.repository;
//
//import java.util.List;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//
//import com.estore.entity.Payment;
//
//@Repository
//public interface PaymentRepository extends JpaRepository<Payment, Integer> {
//
//    // Find Payment by Payment ID
//    @Query("SELECT p FROM Payment p WHERE p.paymentId = :paymentId")
//    Payment findByPaymentId(@Param("paymentId") Integer paymentId);
//
//    // Find Payments by Order ID
//    @Query("SELECT p FROM Payment p WHERE p.order.orderId = :orderId")
//    List<Payment> findByOrderId(@Param("orderId") Integer orderId);
//
//    // Find Payments by Payment Mode
//    @Query("SELECT p FROM Payment p WHERE LOWER(p.paymentMode) = LOWER(:paymentMode)")
//    List<Payment> findByPaymentMode(@Param("paymentMode") String paymentMode);
//
//    // Find Payments by Payment Status
//    @Query("SELECT p FROM Payment p WHERE LOWER(p.paymentStatus) = LOWER(:paymentStatus)")
//    List<Payment> findByPaymentStatus(@Param("paymentStatus") String paymentStatus);
//
//    // Find Payments by Amount
//    @Query("SELECT p FROM Payment p WHERE p.amount = :amount")
//    List<Payment> findByAmount(@Param("amount") Double amount);
//
//}