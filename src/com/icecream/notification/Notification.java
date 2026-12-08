package com.icecream.notification;

// The Observer from the Observer pattern. Order calls update() when something happens.
// This class does not know if the message goes by SMS, mobile or web:
// it only uses the abstract NotificationChannel.
public abstract class Notification implements OrderObserver {

    private final NotificationChannel channel;

    public Notification(NotificationChannel channel) {
        this.channel = channel;
    }

    @Override
    public void update(String message) {
        // First the child class prepares the text, then the channel delivers it
        channel.deliver(format(message));
    }

    // Each type of notification has its own look of the text
    protected abstract String format(String message);
}
