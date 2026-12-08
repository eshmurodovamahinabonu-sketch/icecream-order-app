package com.icecream.notification;

// The base class for all channels. A channel knows WHERE the message goes.
// Every child class decides HOW it is shown (abstract method deliver).
public abstract class NotificationChannel {

    // Phone number, name or email, depending on the channel
    private final String recipient;

    public NotificationChannel(String recipient) {
        this.recipient = recipient;
    }

    // Children use the getter, because the field itself is private
    public String getRecipient() {
        return recipient;
    }

    // Sends the ready text to the customer
    public abstract void deliver(String text);
}
