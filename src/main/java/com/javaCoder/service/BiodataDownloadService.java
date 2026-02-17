package com.javaCoder.service;

import org.springframework.stereotype.Service;

import com.javaCoder.entity.Biodata;
import com.javaCoder.entity.Payment;
import com.javaCoder.repository.PaymentRepository;


@Service
public class BiodataDownloadService {

    private final PaymentRepository paymentRepository;

    public BiodataDownloadService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    // ================= GET BIODATA BY PAYMENT ID =================
    public Biodata getBiodataByPaymentId(String paymentId) {

        Payment payment = paymentRepository.findByPaymentId(paymentId)
                .orElseThrow(() -> new RuntimeException("Invalid Payment ID"));

        if (!"SUCCESS".equalsIgnoreCase(payment.getStatus())) {
            throw new RuntimeException("Payment not completed");
        }

        return payment.getBiodata();
    }

    // ================= EXPORT BIODATA AS TEXT =================
    public String exportAsText(String paymentId) {

        Biodata b = getBiodataByPaymentId(paymentId);

        return """
        Name: %s
        Age: %s
        Gender: %s
        Education: %s
        Profession: %s

        Father: %s (%s)
        Mother: %s (%s)

        Mobile: %s
        Email: %s
        City: %s
        """.formatted(
                b.getFullName(),
                b.getAge(),
                b.getGender(),
                b.getEducation(),
                b.getProfession(),
                b.getFatherName(),
                b.getFatherOccupation(),
                b.getMotherName(),
                b.getMotherOccupation(),
                b.getMobileNumber(),
                b.getEmail(),
                b.getCity()
        );
    }
}
