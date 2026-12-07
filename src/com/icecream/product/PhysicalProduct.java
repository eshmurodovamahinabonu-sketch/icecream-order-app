package com.icecream.product;

public abstract class PhysicalProduct extends Product {

    private int volumeMl;

    public PhysicalProduct(String name, double basePrice, int volumeMl) {
        super(name, basePrice);
        this.volumeMl = volumeMl;
    }

    public int getVolumeMl() {
        return volumeMl;
    }

    public void setVolumeMl(int volumeMl) {
        if (volumeMl <= 0) {
            System.out.println("Volume must be positive - volume was not changed.");
            return;
        }
        this.volumeMl = volumeMl;
    }

    // big products need a bigger box with more ice
    public String getPackagingNote() {
        return volumeMl > 1000 ? "Large insulated box with dry ice" : "Small insulated bag with ice packs";
    }

    // physical products can be customised with toppings, sauces and so on
    @Override
    public boolean isCustomizable() {
        return true;
    }

    @Override
    public String getDeliveryMethod() {
        return "Courier delivery to your address";
    }
}