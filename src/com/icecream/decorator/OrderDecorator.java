package com.icecream.decorator;

import com.icecream.order.OrderCost;
//abstract OrderDecorator is a base for other decorators
public abstract class OrderDecorator implements OrderCost {
    protected final OrderCost wrapped;

    protected OrderDecorator(OrderCost base){
        if (base == null){
            throw new IllegalArgumentException("Wrapped item cannot be null");
        }
        this.wrapped = base;
    }

    @Override
    public double getCost() {
        return wrapped.getCost();
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription();
    }

    protected double roundTwoDecimals(double price){
        return Math.round(price * 100.0)/ 100.0;
    }
}
