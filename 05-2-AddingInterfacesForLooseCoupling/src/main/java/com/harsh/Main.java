package com.harsh;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.annotation.Order;

public class Main {
    public static void main() {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        OrderService order = context.getBean(OrderService.class);
        order.placeOrder();

        // If we simply ask Spring to create this object, Spring may not know what values to pass for name and age
        // User user = new User("Aditya",30); Instead of this, we can use Spring Bean and implement as:
        User user = context.getBean(User.class);
        System.out.println(user.getName() + " " + user.getAge());

        // we want to make Spring handle the CartService as a Bean
        // CartService cs = new CartService();
        // cs.addToCart(); Instead of this, we can use Spring Bean and implement as:
        CartService cart = (CartService) context.getBean("myCart"); // for custom name Bean it is fetched like this
        cart.addToCart();
    }
}