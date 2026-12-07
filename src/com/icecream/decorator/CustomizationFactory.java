package com.icecream.decorator;

import com.icecream.order.OrderCost;

public final class CustomizationFactory {
    private CustomizationFactory(){

    }
    public static OrderCost apply (CustomizationType type, OrderCost base){
        switch (type) {
            case CHOCOLATE_SAUCE : return new ChocolateSauce(base);
            case CARAMEL_SAUCE: return new CaramelSauce(base);
            case SPRINKLES: return new Sprinkles(base);
            case NUTS: return new Nuts(base);
            case GIFT_BOX: return new GiftBox(base);
            case EXPRESS_DELIVERY: return new ExpressDelivery(base);
            case SCHEDULED_DELIVERY: return new ScheduledDelivery(base);
            default: throw new IllegalArgumentException(" Unknown customization type :" + type);
        }
    }
}

