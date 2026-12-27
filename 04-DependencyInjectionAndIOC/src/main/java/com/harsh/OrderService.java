package com.harsh;

import com.harsh.notification.EmailService;
import com.harsh.notification.NotificationService;
import com.harsh.notification.PopUpNotificationService;
import com.harsh.notification.SmsService;

import javax.management.Notification;

public class OrderService {

    // Approach 1: standard java code - Problems: 1)Tight coupled Design(Hard to change), 2)OrderService depends on EmailService and still it creates object of its own dependency
    // EmailService notification = new EmailService();
    // SmsService notification = new SmsService();
    // PopUpNotificationService notification = new PopUpNotificationService();

    // Approach 2: using Interface - Problem: 1)Even though we are using an interface, this line is still a problem Because the object creation is still concrete, 2) OrderService is a business class. Its job should be order-related logic, not deciding which notification object to create. Currently,OrderService is doing two things: 1.Handling order-related logic, 2.Creating and deciding the notification service
    // NotificationService notification = new EmailService();
    // NotificationService notification = new SmsService();
    // NotificationService notification = new PopUpNotificationService();

    // Approach 3: Best Method-> use Dependency Injection
    private NotificationService notification;

    // Type 1 - Constructor Injection : the dependency is provided through the constructor.
    public OrderService(NotificationService notific) {
        this.notification = notific;
    }

    public OrderService() {
    }

    public void placeOrder() {
        System.out.println("Order placed");
        notification.sendNotification();
    }

    // Type 2 - Setter Injection : the dependency is provided through a setter method
    public void setNotification(NotificationService notify) {
        this.notification = notify;
    }
}

/*
In dependecy injection:
1. Instead of creating the dependency inside OrderService, we provide the dependency from outside.
2. Now OrderService does not create EmailService/SmsService/PopUpNotificationService. It simply says:“Give me something that can send a notification.” and That “something” is represented by the NotificationService interface. Hence, we injected the dependency from Main to OrderService.
(Basically, instead of create the object of dependencies on its own -> create a dependency object from outside and inject the created object into constructor of the required class )

Dependency Injection principle - Do not create your dependency. Receive your dependency.(a class should ask what it needs, and not build everything itself. A class receives the objects it depends on from outside, instead of creating
those objects itself)
*/