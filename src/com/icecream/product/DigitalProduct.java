package com.icecream.product;

import java.util.UUID;

public abstract class DigitalProduct extends Product {

    private final String redeemCode;

    public DigitalProduct(String name, double basePrice) {
        super(name, basePrice);
        // the customer gets this short code by email instead of a physical item
        this.redeemCode = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    public String getRedeemCode() {
        return redeemCode;
    }

    // digital products have nothing to add to, so no toppings
    @Override
    public boolean isCustomizable() {
        return false;
    }

    @Override
    public String getDeliveryMethod() {
        return "Code sent to your email";
    }
}