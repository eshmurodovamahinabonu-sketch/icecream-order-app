package com.icecream.decorator;

import com.icecream.order.OrderCost;

public class ExpressDelivery extends OrderDecorator{
    private static final double PRICE = 3.00;


    public ExpressDelivery(OrderCost base) {
        super(base);
    }

    @Override
    public double getCost() {
        return super.getCost() +PRICE;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Express delivery ";





    }
}
