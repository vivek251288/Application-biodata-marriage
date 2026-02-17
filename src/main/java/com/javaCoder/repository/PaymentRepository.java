package com.javaCoder.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.javaCoder.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Optional<Payment> findByPaymentId(String paymentId);
    Optional<Payment> findByOrderId(String orderId);
}
