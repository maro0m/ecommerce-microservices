package com.PaymentService.PaymentService.Controller;

import com.PaymentService.PaymentService.Entity.Payment;
import com.PaymentService.PaymentService.Service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

@RestController
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/payments/process")
    public Map<String, String> processpayment(@RequestBody Map<String, Object> request) {
        Long orderId = Long.valueOf(request.get("orderId").toString());
        double amount = Double.parseDouble(request.get("amount").toString());

        // Create and process payment
        Payment payment = new Payment(orderId,Double.valueOf(amount), "CARD", "PROCESSING");
        Payment processedPayment = paymentService.processPayment(payment);

        // Return simple response
        return Map.of(
                "status", processedPayment.getStatus(),
                "message", "Payment " + processedPayment.getStatus().toLowerCase()

        );
    }
}