//For testing, we may not want to send a real email or SMS. So, we can create a fake implementation.
//Now we can test OrderService without depending on real email or SMS logic

package com.harsh.notification;

public class TestEmailService implements NotificationService {
    @Override
    public void sendNotification() {
        System.out.println("Dummy Email call");
    }
}
