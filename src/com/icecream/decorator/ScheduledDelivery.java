package com.icecream.decorator;

import com.icecream.order.OrderCost;

public class ScheduledDelivery extends OrderDecorator{
    private static final double PRICE = 1.50;

    public ScheduledDelivery(OrderCost base) {
        super(base);
    }

    @Override
    public double getCost() {
        return super.getCost() + PRICE;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Scheduled delivery ";
    }
}
