package com.harsh;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.annotation.Order;

public class Main {
    public static void main() {
        // Manually Coding Dependency injection by creating objects and wiring their dependencies:
        // PaymentService service = new PaymentService();
        // OrderService order = new OrderService(service);
        // order.placeOrder();

        // Reflection:
        // Class<Student> c1 = Student.class; // c1 provides complete runtime information (metadata) about the Student class, including its name, package, fields, methods, constructors, parent class, interfaces, and annotations. NOTE: c1 does not contain the object of Student, It contains metadata about the Student class.

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // OrderService order = new OrderService(); This tight-coupling is not req now, we can write it as
        OrderService order = context.getBean(OrderService.class);
        order.placeOrder();

//        PaymentService payment = context.getBean(PaymentService.class);
//        payment.pay();
    }
}

//class Student{
//    private String name;
//    private int age;
//    public Student () {
//    }
//    public void getAttendance() {
//
//    }
//    public void print() {
//
//    }
//}

/*
1. Reflection in Java is a feature that allows a Java program to inspect and access information about classes, methods, constructors, and fields at runtime. Basically, it stores the Metadata of a class
USAGE: Spring uses this kind of class metadata internally. When we pass a class like this:
new AnnotationConfigApplicationContext(AppConfig.class);
we are giving Spring metadata about the AppConfig class so that Spring can read configuration instructions from it.

2.
*/