package com.harsh;

import org.springframework.stereotype.Component;

@Component // This class is eligible to become a Spring bean. i.e. Objects of OrderService is managed by Spring IOC container
public class PaymentService {
    public void pay() {
        System.out.println("Payment successfully");
    }
}
