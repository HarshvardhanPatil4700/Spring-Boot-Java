package com.harsh;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    static void main() {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        // In Eager Initialization, Spring creates the bean as soon as the application context starts. For singleton beans, this is the default behavior. When we initialize the Spring IoC container (context) the objects (classes with @Component) are created immediately

        // Lazy initialization means: Do not create the bean during startup. Create it only when someone actually asks for it. Here, Spring knows about OrderService and PaymentService, but it does not immediately create the object. Spring only keeps the bean definition. The actual object is created only when someone asks for it
        OrderService order = context.getBean(OrderService.class);
        order.placeOrder();

        // PaymentService payment = context.getBean(PaymentService.class);
    }
}
/*
1. Default Bean initialization :
Singleton -> Eager initialization
Prototype -> Lazy initialization

2. We can make the Lazy initialization in Singleton Bean by using the @Lazy annotation. But for prototype Beans, we cannot make it Eager initialization.
Hence, for Lazy initialization, Either annotate all the classes with @Lazy annotation or make the classes Scope as prototype: @Scope("prototype")
 */