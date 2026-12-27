package com.harsh.notification;

//public class EmailService {  APPROACH 1
public class EmailService implements NotificationService{
    @Override
    public void sendNotification() {
        System.out.println("Email notification sent");
    }
}
