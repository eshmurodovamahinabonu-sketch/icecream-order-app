package com.icecream.product;

public class ScoopIceCream extends PhysicalProduct {

    private String flavour;

    public ScoopIceCream(String flavour, double price) {
        super("Scoop ice cream", price, 120);
        this.flavour = flavour;
    }

    public String getFlavour() {
        return flavour;
    }

    public void setFlavour(String flavour) {
        if (flavour == null || flavour.isBlank()) {
            System.out.println("Flavour cannot be empty - flavour was not changed.");
            return;
        }
        this.flavour = flavour;
    }

    @Override
    public String getDescription() {
        return "Scoop ice cream (" + flavour + ")";
    }
}