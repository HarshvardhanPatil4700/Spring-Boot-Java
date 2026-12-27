package com.harsh;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main() {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        OrderService order = context.getBean(OrderService.class);
        OrderService order2 = context.getBean(OrderService.class);
        System.out.println(order == order2); // it compares the references of both objects. It returns true. It means that Both references point to the same Spring-managed singleton bean(both order and order2 points to same object). This is Singleton Scope

    }
}
