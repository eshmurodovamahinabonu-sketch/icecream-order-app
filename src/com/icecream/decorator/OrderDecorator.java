package com.icecream.decorator;

import com.icecream.order.OrderCost;

public abstract class OrderDecorator implements OrderCost {
    protected final OrderCost wrapped;

    protected OrderDecorator(OrderCost wrapped){
        this.wrapped = wrapped;
    }

    @Override
    public double getCost() {
        return wrapped.getCost();
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription();
    }
}
