package com.harsh;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component // This class is eligible to become a Spring bean. i.e. Objects of OrderService is managed by Spring IOC container
public class OrderService {
    // private PaymentService paymentService = new PaymentService(); The problem here is that OrderService is tightly coupled with PaymentService.Better method is: Dependency Injection -> Now OrderService does not create its dependency. It receives the dependency from outside.

    // @Autowired  -> Field Injection Autowiring
    private final PaymentService paymentService;

    @Autowired  // Constructor Injection Autowiring
    public OrderService (PaymentService paymentService) {
        this.paymentService = paymentService;
    }

//    @Autowired  // Setter Injection Autowiring
//    public void setPaymentService(PaymentService paymentService) {
//        this.paymentService = paymentService;
//    }

    public void placeOrder() {
        paymentService.pay();
        System.out.println("Order placed");
    }
}

/*
1. Spring IoC (Inversion of Control) Container is the core part of the Spring Framework that creates, manages, and maintains the lifecycle of objects (called Beans) and injects their dependencies automatically.
In simple words, instead of creating objects manually using the new keyword, we let the Spring IoC Container create and manage those objects.

2. @Autowired - it is an annotation in Spring used for automatic Dependency Injection (DI). It tells Spring to automatically inject the required dependency (Bean) into a class.

3. In modern Spring, if a bean has only one constructor, writing @Autowired on that constructor is optional. Spring can automatically use that constructor for dependency injection.

4. Types of Autowiring:
1. Constructor Injection – Injects dependency through a constructor.(Best approach recommended)
2. Setter Injection – Injects dependency through a setter method.
3. Field Injection – Injects dependency directly into a class variable. (Not recommended)
*/