package com.harsh;

import com.harsh.notification.EmailService;
import com.harsh.notification.NotificationService;
import com.harsh.notification.SmsService;
import com.harsh.notification.TestEmailService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main() {

        // for Type 1 - Constructor Injection
        // NotificationService notification = new EmailService();
        // // NotificationService notification = new TestEmailService(); To test the Email service. now we dont need to send actual email using EmailService instead we can perform unit testing using TestEmailService
        // OrderService order = new OrderService(notification);
        // order.placeOrder();

        // for Type 2 - Setter Injection
        NotificationService notification = new SmsService();
        // this is for SETTER INJECTION :
        // OrderService order = new OrderService();
        // order.setNotification(notification);

        // this is for CONSTRUCTOR INJECTION :
        OrderService order = new OrderService(notification);
        order.placeOrder();
    }
}

/*
1. In the earlier code, who was controlling the creation of EmailService. The answer is: OrderService was controlling object creation. So the control was inside OrderService.
After Dependency Injection, OrderService no longer creates EmailService.
The object is created outside and passed to OrderService.
This movement of control is called Inversion of Control (IoC)

2. Earlier: The class created what it needed.
Now: The class receives what it needs.
That reversal is called Inversion of Control. It is called “inversion” because the normal control flow is reversed

3. IoC and DI are closely related, but they are not exactly the same.
IoC is the Principle and DI is the Technique to achieve that principle
In simple words: IoC is the idea and Dependency Injection is one way to implement that idea.
When we give dependencies from outside instead of creating them inside the class, we are using Dependency Injection to achieve Inversion of Control.

4.In plain Java, we moved object creation outside OrderService.But now Main is doing all the object creation and wiring
This is fine for small applications. But in large applications, there may be hundreds of classes and dependencies.
If Main creates and connects everything manually, it becomes messy.
So we need something that can:Create objects,Manage objects,Connect objects together
That is where Spring comes in.
Spring provides an external system called the Spring IoC Container. The Spring IoC Container is responsible for:
Creating objects, Managing objects, Injecting dependencies, Connecting classes together.
In plain Java, Main was acting like a small container.
In Spring, the Spring IoC Container does this work automatically
*/