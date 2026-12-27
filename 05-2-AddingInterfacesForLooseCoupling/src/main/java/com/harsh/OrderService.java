package com.harsh;

import com.harsh.payment.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
    private final PaymentService paymentService;

    @Autowired  // Constructor Injection Autowiring (Optional, as it has only one constructor)
    // It has 2 qualifying beans of PaymentService: CardPayment, UpiPayment. Hence, we need to decide only one bean for implementation using annotations: @Primary, @Qualifier
    // public OrderService (PaymentService paymentService) {
    public OrderService (@Qualifier("cp") PaymentService paymentService) {
        this.paymentService = paymentService;
    }

//    @Autowired  // Setter Injection Autowiring
//    public void setPaymentService(PaymentService paymentService) {
//        this.paymentService = paymentService;
//    }

    public void placeOrder() {
        paymentService.pay();
        System.out.println("Order placed");
    }
}

/*
1.
Spring sees: OrderService needs PaymentService.
But inside the container, Spring has two matching beans:
upiPaymentService  -> UPIPaymentService  -> PaymentService
cardPaymentService -> CardPaymentService -> PaymentService
Both are valid implementations of PaymentService
Now Spring is confused: Should I inject UPIPaymentService? or Should I inject CardPaymentService?
This is a bean ambiguity problem. We can solve it using:
@Primary
@Qualifier

2. What happens when both @Primary and @Qualifier are used?
@Qualifier gets higher priority than @Primary.
Reason:
- @Primary specifies the default Bean when multiple Beans of the same type are available.
- @Qualifier explicitly specifies which Bean should be injected.
- Therefore, the specific choice (@Qualifier) takes priority over the default choice (@Primary)
 */