package com.harsh.payment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Qualifier("cp")
public class CardPayment implements PaymentService{
    @Override
    public void pay() {
        System.out.println("Paying via Card");
    }
}

/*
1. @Primary : it is used when one implementation should be the default choice. This tells Spring:If multiple PaymentService beans are available,prefer this one by default.
2. @Qualifier : It is used when we want to explicitly choose a specific bean.
public OrderService(@Qualifier("cardPaymentService") PaymentService paymentService) {
    this.paymentService = paymentService;
}
This tells Spring: Inject the bean named cardPaymentService here.
3. @Component("cp") : Assigns a custom name to a Bean.
@Qualifier("cp") : Selects a specific Bean for dependency injection.
 */