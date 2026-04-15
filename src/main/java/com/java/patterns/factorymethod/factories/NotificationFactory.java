package com.java.patterns.factorymethod.factories;

import com.java.patterns.factorymethod.concreteproducts.Notification;

public abstract class NotificationFactory {
    // This is the Factory Method
    public abstract Notification createNotification();

    // Core business logic that uses the factory method
    public void sendNotification() {
        Notification notification = createNotification();
        notification.notifyUser();
    }
}