package com.OrderService.OrderService.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String orderNumber;
    private String item;
    private double amount;
    private String status; // "CREATED", "PAID", "FAILED"

    public Long getId()
    { return id; }

    public void setId(Long id)
    { this.id = id; }

    public String getOrderNumber()
    { return orderNumber; }

    public void setOrderNumber(String orderNumber)
    { this.orderNumber = orderNumber; }

    public String getItem()
    { return item; }


    public void setItem(String item)
    { this.item = item; }

    public double getAmount()
    { return amount; }

    public void setAmount(double amount)
    { this.amount = amount; }

    public String getStatus()
    { return status; }

    public void setStatus(String status)
    { this.status = status; }
}