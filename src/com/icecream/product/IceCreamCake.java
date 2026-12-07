package com.icecream.product;

public class IceCreamCake extends PhysicalProduct {

    private int servings;

    public IceCreamCake(double price) {
        super("Ice cream cake", price, 1500);
        this.servings = 8;
    }

    public int getServings() {
        return servings;
    }

    public void setServings(int servings) {
        if (servings <= 0) {
            System.out.println("Servings must be positive - servings were not changed.");
            return;
        }
        this.servings = servings;
    }

    @Override
    public String getDescription() {
        return "Ice cream cake (" + servings + " servings)";
    }
}