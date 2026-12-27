package com.harsh;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
    private PaymentService paymentService;

//    public OrderService(PaymentService paymentService) { //CONSTRUCTOR INJECTION (cannot resolve circular dependency)
//        this.paymentService = paymentService;
//    }

    @Autowired
    public void setPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }


    public void placeOrder() {
        paymentService.pay();
        // call the getOrdderDetails() here as it is responsibility of OrderService. Hence, CD is resolved by spliting teh responsibility to the req entity
        getOrderDetails();
        System.out.println("Order placed");
    }

    public void getOrderDetails() {
        System.out.println("Order details");
    }
}
/*
1. Here, Circular dependency occurs bcoz the placeOrder() of OrderService calls pay() of PaymentService which internally calls getOrderDetails() of OrderService. To solve the Circular Dependency the best solution is refactoring. we need to split the responsibilities either of OrderService or PaymentService

2. Possible Ways to Avoid Circular Dependency (Refactoring) :
1. Two services depend on each other: Move shared logic into a third service.
2. One service has too many responsibilities: Split responsibilities between different classes.
3. Both classes depend on each other's internal behaviour: Use interfaces or event-based communication.
4. A service handles both orchestration and business logic: Create a separate coordinator or orchestrator class.
 */