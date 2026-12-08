package com.icecream.decorator;

import com.icecream.order.OrderCost;
//Factory is creational pattern, and it creates the right decorator for a customization.
public final class CustomizationFactory {
    private CustomizationFactory(){

    }
    //wraps the base item in the decorator for the chosen one
    public static OrderCost apply (CustomizationType type, OrderCost base){
        return switch (type) {
            case CHOCOLATE_SAUCE -> new ChocolateSauce(base);
            case CARAMEL_SAUCE -> new CaramelSauce(base);
            case SPRINKLES -> new Sprinkles(base);
            case NUTS -> new Nuts(base);
            case GIFT_BOX -> new GiftBox(base);
            case EXPRESS_DELIVERY -> new ExpressDelivery(base);
            case SCHEDULED_DELIVERY -> new ScheduledDelivery(base);
            default -> throw new IllegalArgumentException(" Unknown customization type :" + type);
        };
    }
}

