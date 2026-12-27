package com.harsh;

import org.springframework.stereotype.Component;

@Component
public class A {
    private OrderService orderService;

    public A(OrderService orderService) {
        System.out.println("A created");
        this.orderService = orderService;
    }
}
