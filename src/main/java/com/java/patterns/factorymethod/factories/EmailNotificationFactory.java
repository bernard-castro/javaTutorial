package com.java.patterns.factorymethod.factories;

import com.java.patterns.factorymethod.concreteproducts.EmailNotification;
import com.java.patterns.factorymethod.concreteproducts.Notification;

public class EmailNotificationFactory extends NotificationFactory {
    @Override
    public Notification createNotification() {
        return new EmailNotification();
    }
}