package com.icecream.decorator;

import com.icecream.order.OrderCost;
// Decorator Caramel Sauce
public class CaramelSauce extends OrderDecorator{

    private  static final double PRICE = 0.80;

    public CaramelSauce(OrderCost base) {
        super(base);
    }

    @Override
    public double getCost() {
        return super.getCost() + PRICE;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Caramel Sauce ";
    }
}
