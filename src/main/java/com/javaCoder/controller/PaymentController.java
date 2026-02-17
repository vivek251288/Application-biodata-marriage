package com.javaCoder.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.javaCoder.service.PaymentService;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin("*")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    // STEP 1️⃣ → CONTINUE TO PAYMENT
    @PostMapping("/create-order")
    public Map<String, Object> createOrder(
            @RequestParam Long biodataId,
            @RequestParam String email,
            @RequestParam String mobile) throws Exception {

        return service.createOrder(biodataId, email, mobile);
    }

    // STEP 2️⃣ → PAYMENT SUCCESS CALLBACK
    @PostMapping("/verify")
    public ResponseEntity<String> verify(@RequestBody Map<String, String> data) {

        service.verifyPayment(
                data.get("razorpay_order_id"),
                data.get("razorpay_payment_id"),
                data.get("razorpay_signature")
        );

        return ResponseEntity.ok("Payment verified");
    }
}
