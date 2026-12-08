package com.icecream.notification;

// The text for the website starts with the word "Notice".
public class WebNotification extends Notification {

    private static final String PREFIX = "Notice: ";

    public WebNotification(NotificationChannel channel) {
        super(channel);
    }

    @Override
    protected String format(String message) {
        return PREFIX + message;
    }
}