package com.harsh;

import org.springframework.stereotype.Component;

@Component
public class OrderService {
    public OrderService() {
        System.out.println("OrderService created");
    }

    public void placeOrder() {
        System.out.println("Order placed");
    }
}
/*
1. In Singleton scope, Spring creates exactly one object for a bean definition inside the Spring container, stores it, and returns the same object whenever needed. Even if we call the Object from IoC container using getBean() or dependency injection still it creates only one object and shares the references for other calls
NOTE: The Singleton scope is by default for Spring beans. we do need to mention the scope of beans explicitly as:
@Scope("singleton")  {It is OPTIONAL}

2. Spring singleton does not mean: Only one object of this class can ever exist in the JVM
We can still manually create an object: PaymentService p = new PaymentService();
But this object is not managed by Spring.
Spring singleton means: Inside this Spring container, for this bean definition, Spring keeps one shared object.

3. Singleton Is Per Bean Definition, Not Per Class
Consider this example:
@Bean
public User createUser() {
    return new User();
}

@Bean
public User createUser2() {
    return new User();
}
Spring creates two different bean definitions: createUser, createUser2
Both are singleton by default.
So Spring creates:
createUser  → one User object
createUser2 → one User object
Total: 2 bean definitions, 2 singleton objects
Therefore: In Spring, singleton means one object per bean name or bean definition inside the Spring container.
It does not mean one object per class
 */
