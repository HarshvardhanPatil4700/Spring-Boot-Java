package com.harsh;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main() {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        OrderService order = context.getBean(OrderService.class);
        OrderService order2 = context.getBean(OrderService.class);
        System.out.println(order == order2); // it compares the references of both objects. It returns false. It means that references point to the different Spring-managed bean(order and order2 points to different object). This is Prototype Scope Because each request gives a new object.
    }
}
/*
1. Here, the order and order2 are calling OrderService object from IoC container through getBean()
and A, B are calling OrderService object from IoC container through Dependency Injection
as OrderService object has Prototype scope. Hence, Spring creates a new object every time that bean is requested from the container.
The output is:
OrderService created  -> object created due to Dependency injection of OrderService in A
A created
OrderService created  -> object created due to Dependency injection of OrderService in B
B created
OrderService created  -> object created due to getBean() called by order
OrderService created  -> object created due to getBean() called by order2
false

2. In Spring, Singleton and Prototype bean scopes differ in when and how objects are created.
1. Singleton – Eager Initialization : Spring creates the bean at the time of application startup. Only one object is created for the entire Spring container. The same object is shared whenever requested.
Example: Imagine a Student class.
@Component
public class Student {
    public Student() {
        System.out.println("Student object created");
    }
}
When the Spring application starts, Spring creates the Student object even if we haven't requested it yet.
If we request the bean multiple times:
Student s1 = context.getBean(Student.class);
Student s2 = context.getBean(Student.class);
System.out.println(s1 == s2); // true -> Both references point to the same object.

2. Prototype – Lazy Initialization : Spring creates a new bean object whenever it is requested. A new object is created for every getBean() call. Objects are not shared.
Example:
@Component
@Scope("prototype")
public class Student {
    public Student() {
        System.out.println("Student object created");
    }
}
When the application starts, Spring does not create the Student object.
When we request it:
Student s1 = context.getBean(Student.class);
Student s2 = context.getBean(Student.class);
System.out.println(s1 == s2); // false
Two different objects are created.

NOTE: For Prototype scope, a new object is created for every getBean() call. It is not automatically created every time dependency injection (DI) happens. Example: getBean() called twice → 2 different objects. Dependency injected once into a Singleton bean → normally only 1 Prototype object is injected and reused by that Singleton.
*/