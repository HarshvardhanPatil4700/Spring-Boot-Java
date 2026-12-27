package com.harsh;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentService {
    private OrderService orderService;

//    public PaymentService(OrderService orderService) { //CONSTRUCTOR INJECTION (cannot resolve circular dependency)
//        this.orderService = orderService;
//    }

    @Autowired
    public void setOrderService(OrderService orderService) {
        this.orderService = orderService;
    }

    public void pay() {
        System.out.println("Payment done");
        // Not its responsibility
        // orderService.getOrderDetails();
    }
}
/*
the Circular dependency removal requires refactoring.
The placeOrder() calls pay()
the pay() must look only into payment status and related info but it is also calling getOrderDetails() unnecessarily due to which CD occurs(Problem: One service has too many responsibilities. Solution: Split responsibilities between different classes)
 */