package com.icecream.notification;

// The text for the mobile app starts with a tag, so it is easy to recognize.
public class MobileNotification extends Notification {

    private static final String PREFIX = "[ICE CREAM] ";

    public MobileNotification(NotificationChannel channel) {
        super(channel);
    }

    @Override
    protected String format(String message) {
        return PREFIX + message;
    }
}
