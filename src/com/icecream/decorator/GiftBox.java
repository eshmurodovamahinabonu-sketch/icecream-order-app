package com.icecream.decorator;

import com.icecream.order.OrderCost;
//Gift box to wrap the order
public class GiftBox extends OrderDecorator{
    private static final double PRICE = 2.00;

    public GiftBox(OrderCost base) {
        super(base);
    }

    @Override
    public double getCost() {
        return super.getCost() + PRICE;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Gift Box ";
    }
}
