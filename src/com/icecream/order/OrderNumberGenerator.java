package com.icecream.order;

public class OrderNumberGenerator {

    // the only object of this class, shared by the whole program
    private static OrderNumberGenerator instance;
    private int counter;

    private OrderNumberGenerator() {
        counter = 1000;
    }

    public static OrderNumberGenerator getInstance() {
        if (instance == null) {
            instance = new OrderNumberGenerator();
        }
        return instance;
    }

    public String nextOrderNumber() {
        counter++;
        return "ICE-" + counter;
    }
}