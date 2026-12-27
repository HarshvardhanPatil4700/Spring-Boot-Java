package com.harsh;

import com.harsh.simple.A;
import com.harsh.simple.B;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main() {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        OrderService order = context.getBean(OrderService.class);
        order.placeOrder();

        // A a = new A(new B(new A(new B()))); Error 1
        // A a = new A(); StackOverflowError: A() calls B() -> B() calls A() -> A() calls B() -> loop continues until stack overflows
    }
}
/*
1. What happens in Spring?
    1. Spring tries to create the OrderService bean.
    2. OrderService requires PaymentService.
    3. Spring tries to create the PaymentService bean.
    4. PaymentService requires OrderService.
    5. Spring detects a circular dependency.
Result: Spring Boot generally throws BeanCurrentlyInCreationException or a related circular-reference error, particularly with constructor injection

2. In Constructor Injection: The dependency is required when the object is created. So, Spring cannot create the object without its dependency.
But in Setter Injection: Spring can create the object first and inject the dependency later. Because of this, it can sometimes resolve circular dependencies.

3. Why Setter/Field Circular Dependency May Work?
In Setter/Field Injection:
    1. Spring creates the empty objects first.
    2. Then, it injects dependencies into those objects.
    3. Because objects are already created, Spring may resolve the circular dependency.
Example: OrderService depends on PaymentService, and PaymentService depends on OrderService. Spring can create both objects first and inject their dependencies afterward.
Note: Constructor injection does not allow this because dependencies are required before object creation. Field and setter injection may allow circular dependencies with Spring's singleton beans.

4. BASICALLY, the Spring and Field injection create the empty object by calling the default constructor (OrderService(), PaymentService() separately) which do not contain the call to each other and hence after creating objects it can inject dependencies. But in CONSTRUCTOR INJECTION, it calls the parameterized CONSTRUCTOR first to create the object which contains call to each other Due to which circular dependency occur.

5. in setter or field injection :-
Conceptually, Spring can say:
I have created OrderService object, but it is not fully initialized yet. Still, I can keep an early reference to it.
Now I create PaymentService. PaymentService needs OrderService. I can give it the early reference of OrderService. Then I come back and inject PaymentService into OrderService

in constructor injection :- I need to create OrderService object,but it needs PaymentService object which again needs OrderService object -> causing Circular dependency
 */