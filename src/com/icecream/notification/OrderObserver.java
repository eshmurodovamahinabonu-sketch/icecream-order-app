package com.icecream.notification;

// The Observer contract. Order calls update() every time something happens
// (item added, payment done, order cancelled) and does not care
// who receives the message: SMS, mobile app or web.
public interface OrderObserver {
    //Receives the text of the event
    void update (String message);
}
