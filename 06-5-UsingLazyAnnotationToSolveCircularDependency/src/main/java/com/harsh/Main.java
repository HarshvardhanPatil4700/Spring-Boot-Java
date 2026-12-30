package com.harsh;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    static void main() {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        OrderService order = context.getBean(OrderService.class);
        order.placeOrder();
    }
}
/*
There is circular dependency: The OrderService has PaymentService as Dependency and PaymentService has OrderService as dependency via constructor injection Hence it forms a CIRCULAR DEPENDENCY
Using @Lazy: Here, Spring does not need to create the real PaymentService immediately while creating OrderService. It can inject a proxy. The real PaymentService is resolved later when it is actually used.
 */