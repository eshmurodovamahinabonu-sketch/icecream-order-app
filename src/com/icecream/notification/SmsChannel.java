package com.icecream.notification;

import static java.lang.System.out;

// Sends the text as an SMS. The recipient is the phone number.
public class SmsChannel extends NotificationChannel {

    public SmsChannel(String phone) {
        super(phone);
    }

    @Override
    public void deliver(String text) {
        out.println("[SMS to " + getRecipient() + "] " + text);
    }
}
