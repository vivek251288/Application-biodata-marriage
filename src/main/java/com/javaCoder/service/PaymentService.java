package com.javaCoder.service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import com.javaCoder.entity.Biodata;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.javaCoder.entity.Payment;
import com.javaCoder.repository.BiodataRepository;
import com.javaCoder.repository.PaymentRepository;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;

@Service
public class PaymentService {

    @Value("${razorpay.key.id}")
    private String keyId;

    @Value("${razorpay.key.secret}")
    private String keySecret;

    private final PaymentRepository paymentRepo;
    private final BiodataRepository biodataRepo;

    public PaymentService(PaymentRepository paymentRepo,
                          BiodataRepository biodataRepo) {
        this.paymentRepo = paymentRepo;
        this.biodataRepo = biodataRepo;
    }

    // ================= CREATE ORDER =================
    public Map<String, Object> createOrder(Long biodataId,
                                           String email,
                                           String mobile) throws Exception {

        RazorpayClient client = new RazorpayClient(keyId, keySecret);

        JSONObject options = new JSONObject();
        options.put("amount", 9900); // ₹99 in paise
        options.put("currency", "INR");
        options.put("receipt", "rcpt_" + UUID.randomUUID());

        Order order = client.orders.create(options);
//<!-check Biodata class->
        Biodata biodata = biodataRepo.findById(biodataId)
                .orElseThrow(() -> new RuntimeException("Biodata not found"));

        Payment payment = new Payment();
        payment.setOrderId(order.get("id"));
        payment.setAmount(99);
        payment.setStatus("CREATED");
        payment.setEmail(email);
        payment.setMobile(mobile);
        payment.setBiodata(biodata);

        paymentRepo.save(payment);

        Map<String, Object> response = new HashMap<>();
        response.put("orderId", order.get("id"));
        response.put("key", keyId);
        response.put("amount", 9900);
        response.put("email", email);
        response.put("mobile", mobile);

        return response;
    }

    // ================= VERIFY PAYMENT =================
    public void verifyPayment(String orderId,
                              String paymentId,
                              String signature) {

        Payment payment = paymentRepo.findAll().stream()
                .filter(p -> p.getOrderId().equals(orderId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Order not found"));

        payment.setPaymentId(paymentId);
        payment.setStatus("SUCCESS");

        paymentRepo.save(payment);
    }
}
