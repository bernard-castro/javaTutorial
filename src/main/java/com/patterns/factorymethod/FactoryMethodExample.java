package com.patterns.factorymethod;

import com.patterns.factorymethod.factories.EmailNotificationFactory;
import com.patterns.factorymethod.factories.NotificationFactory;
import com.patterns.factorymethod.factories.SMSNotificationFactory;

public class FactoryMethodExample {
    public static void main(String[] args) {
        // Based on logic, choose the specific factory
        NotificationFactory factory = new EmailNotificationFactory();
        factory.sendNotification(); // Output: Sending an Email notification.

        factory = new SMSNotificationFactory();
        factory.sendNotification(); // Output: Sending an SMS notification.
    }
}