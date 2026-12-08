package com.icecream.decorator;

import com.icecream.order.OrderCost;
//decorator nuts
public class Nuts extends OrderDecorator{
    private static final double PRICE = 0.70;

    public Nuts(OrderCost base){
        super(base);
    }

    @Override
    public double getCost() {
        return super.getCost() + PRICE;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Nuts ";
    }
}
