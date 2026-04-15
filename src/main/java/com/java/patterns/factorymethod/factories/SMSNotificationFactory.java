package com.java.patterns.factorymethod.factories;

import com.java.patterns.factorymethod.concreteproducts.Notification;
import com.java.patterns.factorymethod.concreteproducts.SMSNotification;

public class SMSNotificationFactory extends NotificationFactory {
    @Override
    public Notification createNotification() {
        return new SMSNotification();
    }
}