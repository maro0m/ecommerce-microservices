package com.OrderService.OrderService.Controller;
//testing

import com.OrderService.OrderService.Entity.Order;
import com.OrderService.OrderService.Service.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
// feign client
//rest templet
@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<Order> createorder(@RequestBody Order order) {
        Order corder = orderService.createOrder(order);
        return ResponseEntity.ok(corder);
    }

    @PostMapping("/{orderId}/pay")
    public ResponseEntity<Order> processpayment(@PathVariable Long orderId) {
        Order order = orderService.processPayment(orderId);
        return ResponseEntity.ok(order);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrder(@PathVariable Long id) {
        Order order = orderService.getOrder(id);
        return ResponseEntity.ok(order);
    }
}
