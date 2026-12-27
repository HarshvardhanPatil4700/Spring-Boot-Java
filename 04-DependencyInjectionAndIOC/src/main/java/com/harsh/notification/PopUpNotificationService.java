package com.harsh.notification;

//public class PopUpNotificationService {  APPROACH 3
public class PopUpNotificationService implements NotificationService {
    @Override
    public void sendNotification() {
        System.out.println("Pop-up notification sent");
    }
}
