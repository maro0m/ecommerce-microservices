package com.OrderService.OrderService.Service;

import com.OrderService.OrderService.Entity.Order;
import com.OrderService.OrderService.Repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepo;

    public Order createOrder(Order order) {
        order.setOrderNumber(UUID.randomUUID().toString());
        order.setStatus("CREATED");
        return orderRepo.save(order);
    }

    public Order processPayment(Long orderId) {
        Order order = orderRepo.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        // Call payment service
      String paymentUrl = "http://localhost:8082/payments/process";




        // Create payment request
        Map<String, Object> paymentRequest = new HashMap<>();
        paymentRequest.put("orderId", orderId);
        paymentRequest.put("amount", order.getAmount());



        // Send to payment service using rest template
        //POSTing the given object to the URI template,
        // and returns the representation found in the response
        RestTemplate restTemplate = new RestTemplate();
        Map response = restTemplate.postForObject(paymentUrl, paymentRequest, Map.class);




        // Check payment result
        if ("SUCCESS".equals(response.get("status"))) {
            order.setStatus("PAID");
        } else {
            order.setStatus("FAILED");
        }

        return orderRepo.save(order);
    }

    public Order getOrder(Long id) {
        return orderRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }
}