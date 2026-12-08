package com.icecream.notification;

import static java.lang.System.out;

// Sends the text as a push notification. The recipient is the customer name.
public class MobileChannel extends NotificationChannel {

    public MobileChannel(String customerName) {
        super(customerName);
    }

    @Override
    public void deliver(String text) {
        out.println("[Push notification to " + getRecipient() + "] " + text);
    }
}
