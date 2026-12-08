package com.icecream.notification;

import static java.lang.System.out;

// Shows the text as a web notification. The recipient is the email.
public class WebChannel extends NotificationChannel {

    public WebChannel(String email) {
        super(email);
    }

    @Override
    public void deliver(String text) {
        out.println("[Web notification for " + getRecipient() + "] " + text);
    }
}