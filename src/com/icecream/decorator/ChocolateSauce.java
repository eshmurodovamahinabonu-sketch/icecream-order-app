package com.icecream.decorator;

import com.icecream.order.OrderCost;
//Decorator Chocolate Sauce
public class ChocolateSauce extends OrderDecorator{
    private static final double PRICE = 0.80;

    public ChocolateSauce(OrderCost base){
        super(base);
    }

    @Override
    public double getCost() {
        return super.getCost() + PRICE;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Chocolate Sauce ";
    }
}
