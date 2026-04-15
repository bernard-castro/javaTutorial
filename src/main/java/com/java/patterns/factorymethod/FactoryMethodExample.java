package com.java.patterns.factorymethod;

import com.java.patterns.factorymethod.factories.EmailNotificationFactory;
import com.java.patterns.factorymethod.factories.NotificationFactory;
import com.java.patterns.factorymethod.factories.SMSNotificationFactory;

public class FactoryMethodExample {
    public static void main(String[] args) {
        // Based on logic, choose the specific factory
        NotificationFactory factory = new EmailNotificationFactory();
        factory.sendNotification(); // Output: Sending an Email notification.

        factory = new SMSNotificationFactory();
        factory.sendNotification(); // Output: Sending an SMS notification.
    }
}