package com.icecream.product;

import com.icecream.decorator.OrderCost;

public abstract class Product implements OrderCost {
    private final String name;
    private final double basePrice;

    public Product(String name, double basePrice) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be empty.");
        }
        if (basePrice < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        this.name = name;
        this.basePrice = basePrice;
    }

    public String getName() { return name; }
    public double getBasePrice() { return basePrice; }

    @Override public double getCost() { return basePrice; }
    @Override public String getDescription() { return name; }

    public abstract String getDeliveryMethod();
    public abstract boolean isCustomizable();
}
