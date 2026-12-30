package com.harsh;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
// for the Eager initialization, we don't need any annotation for it as it is the default behavior of Spring beans
// for the Lazy initialization, we need an annotation for it as:
@Lazy
public class OrderService {
    PaymentService paymentService;

//    public OrderService() {
//        System.out.println("OrderService created");
//    }

    // public OrderService(PaymentService paymentService) {
    // Here, Spring does not need to create the real PaymentService immediately while creating OrderService. It can inject a proxy. The real PaymentService is resolved later when it is actually used
    public OrderService(@Lazy PaymentService paymentService) {
        this.paymentService = paymentService;
        System.out.println("OrderService created");
    }

    public void placeOrder() {
        paymentService.pay();
        System.out.println("Order placed");
    }
}
/*
here, OrderService is depended on PaymentService. Therefore, PaymentService is dependency of OrderService
There are following choices:
1. OrderService & PaymentService -> both are Eager (default). Even if we don't ask for the objects and only call the context the output will be:
O/p = PaymentService created
      OrderService created

2. OrderService - Lazy & PaymentService - Eager (default). and we only call the context
O/p = PaymentService created
Bcoz only object of PaymentService is craeted and injected in OrderService

3. OrderService & PaymentService -> both are Lazy (@Lazy). If we don't ask for the objects and only call the context the output will be:
O/p =
and if we call the context and both OrderService & PaymentService objects through getBean() then o/p will be:
O/p = PaymentService created
      OrderService created

4. OrderService - Eager(default) & PaymentService - Lazy(@Lazy). and we only call the context only
O/p = PaymentService created
      OrderService created
Bcoz PaymentService is dependency of OrderService. hence, when we call the context the dependency of OrderService (Eager) i.e PaymentService is created and then the OrderService is created
We can also write it as:
public OrderService(@Lazy PaymentService paymentService) {
    System.out.println("OrderService created");
}
Instead of writing it above PaymentService class defn

5. OrderService - Eager & PaymentService - Lazy and DI is as follows: public OrderService(@Lazy PaymentService paymentService)
As OrderService object is created as it is Eager, and No Object of PaymentService is created as it is has no call and it is Lazy
Also The Autowiring will not happen bcoz The DI is Lazy. It will be created only when the placeOrder() is called which calls PaymentService

 */
