package com.harsh.notification;

//public class SmsService {  APPROACH 1
public class SmsService implements NotificationService {
    @Override
    public void sendNotification() {
        System.out.println("SMS notification sent");
    }
}
