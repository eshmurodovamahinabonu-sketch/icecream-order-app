package com.icecream.notification;

// A short text for SMS: it starts with a prefix and is never longer than 70 characters.
public class SmsNotification extends Notification {

    private static final String PREFIX = "IceCream: ";
    private static final int MAX_LENGTH = 70;

    public SmsNotification(NotificationChannel channel) {
        super(channel);
    }

    @Override
    protected String format(String message) {
        String text = PREFIX + message;
        // Too long: keep 67 characters and add "...", so the whole text is 70
        if (text.length() > MAX_LENGTH) {
            text = text.substring(0, MAX_LENGTH - 3) + "...";
        }
        return text;
    }
}
