package com.icecream.decorator;

import com.icecream.order.OrderCost;
// extra sprinkle decorator for the product
public class Sprinkles extends OrderDecorator{
    private static final double PRICE = 0.50; //the price is the same for sprinkles

    public Sprinkles(OrderCost base) {
        super(base);
    }

    @Override
    public double getCost() {
        return super.getCost() + PRICE;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + "+ Sprinkles";
    }
}
