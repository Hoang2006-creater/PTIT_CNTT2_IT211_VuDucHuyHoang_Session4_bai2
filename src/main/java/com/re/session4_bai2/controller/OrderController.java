package com.re.session4_bai2.controller;

import com.re.session4_bai2.model.dto.OrderRequest;
import com.re.session4_bai2.model.entity.Order;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
    @PostMapping
    public Order createOrder(@RequestBody OrderRequest request) {
        String orderId = UUID.randomUUID().toString();
        return new Order(orderId,request.getCustomerName(),request.getAddress(),request.getProductId(),request.getQuantity());
    }
}
