package com.harsh;

import org.springframework.stereotype.Component;

@Component
public class B {
    private OrderService orderService;

    public B(OrderService orderService) {
        System.out.println("B created");
        this.orderService = orderService;
    }
}
