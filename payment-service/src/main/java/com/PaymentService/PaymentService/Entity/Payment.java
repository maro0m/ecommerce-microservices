package com.PaymentService.PaymentService.Entity;

import jakarta.persistence.*;

import lombok.Data;


import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data

@Table(name = "payments")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long orderId;
    private double amount;
    private String paymentMethod;
    private String status;

    private LocalDateTime paymentDate;

    public Payment() {}

    public Payment(Long orderId, double amount, String paymentMethod, String status) {
        this.orderId = orderId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.status = status;
        this.paymentDate = LocalDateTime.now();

    }

}