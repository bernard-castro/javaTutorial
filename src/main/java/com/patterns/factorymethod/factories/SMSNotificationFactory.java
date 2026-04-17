package com.patterns.factorymethod.factories;

import com.patterns.factorymethod.concreteproducts.Notification;
import com.patterns.factorymethod.concreteproducts.SMSNotification;

public class SMSNotificationFactory extends NotificationFactory {
    @Override
    public Notification createNotification() {
        return new SMSNotification();
    }
}