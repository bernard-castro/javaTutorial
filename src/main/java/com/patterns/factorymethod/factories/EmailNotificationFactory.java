package com.patterns.factorymethod.factories;

import com.patterns.factorymethod.concreteproducts.EmailNotification;
import com.patterns.factorymethod.concreteproducts.Notification;

public class EmailNotificationFactory extends NotificationFactory {
    @Override
    public Notification createNotification() {
        return new EmailNotification();
    }
}