package com.icecream.product;

import java.util.Locale;

public class GiftCard extends DigitalProduct {

    public GiftCard(double value) {
        super("Gift card", value);
    }

    // the price of a gift card is the same as the value on it
    @Override
    public String getDescription() {
        return "Gift card ($" + String.format(Locale.US, "%.2f", getBasePrice()) + ")";
    }
}