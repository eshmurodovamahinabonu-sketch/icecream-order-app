package com.icecream;

import com.icecream.decorator.*;
import com.icecream.order.OrderCost;
import com.icecream.product.*;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Trio Ice Cream Shop!");
        System.out.println();
        ScoopIceCream vanilla = new ScoopIceCream("Vanilla", 2.50);
        System.out.println("=====ScoopIceCream====");
        System.out.println("Name: " + vanilla.getName());
        System.out.println("Description: " + vanilla.getDescription());
        System.out.println("Base price: $" + vanilla.getBasePrice());
        System.out.println("Volume: " + vanilla.getVolumeMl() + "ML");
        System.out.println("Packaging: " + vanilla.getPackagingNote());
        System.out.println("Delivery: " + vanilla.getDeliveryMethod());
        System.out.println("Customizable: " + vanilla.isCustomizable());
        System.out.println();
        vanilla.setFlavour("Mint");
        System.out.println("Flavour after change: " + vanilla.getFlavour());
        vanilla.setVolumeMl(150);
        System.out.println("Volume after change: " + vanilla.getVolumeMl() + "ML");

        System.out.println();
        System.out.println("====IceCreamCake====");
        IceCreamCake cake = new IceCreamCake(18.00);
        System.out.println("Description: " + cake.getDescription());
        System.out.println("Servings: " + cake.getServings());
        cake.setServings(8);
        System.out.println("Servings after it changed: " + cake.getServings());
        System.out.println("Cake price: $" + cake.getCost());

        System.out.println();
        System.out.println("====Gift Card====");
        GiftCard giftCard = new GiftCard(20.00);
        System.out.println("Description: " + giftCard.getDescription());
        System.out.println("Price of GiftCard: $" + giftCard.getCost());
        System.out.println("Customizable: " + giftCard.isCustomizable());
        System.out.println("Delivery: " + giftCard.getDeliveryMethod());
        System.out.println("Redeem code: " + giftCard.getRedeemCode());
        System.out.println();

        System.out.println("====MonthlyPass====");
        MonthlyPass pass = new MonthlyPass(15.00);
        System.out.println("Description: " + pass.getDescription());
        System.out.println("Scoops per month: " + pass.getScoopsPerMonth());
        pass.setScoopsPerMonth(30);
        System.out.println("Scoops per month after the change: " + pass.getScoopsPerMonth());
        System.out.println("Redeem code: " + pass.getRedeemCode());
        System.out.println();

        System.out.println("====List of Products====");
        List<Product> shelf = new ArrayList<>();
        shelf.add(vanilla);
        shelf.add(cake);
        shelf.add(giftCard);
        shelf.add(pass);
        for (Product product : shelf) {
            System.out.println(product.getName() + " : " + product.getDeliveryMethod()
            + " | customizable: " + product.isCustomizable() + " | cost: $" + product.getCost());
        }
        System.out.println();

        System.out.println("=====Product Factory====");
        String[] menu = ProductFactory.getMenu();
        for (int i = 0; i < menu.length; i++){
            Product item = ProductFactory.create(i + 1);
            System.out.println((i + 1) + " - " + menu[i] +
                    " : $" + item.getCost());

        }
        System.out.println();

        System.out.println("====Decorators====");
        OrderCost baseScoop = new ScoopIceCream("Chocolate", 2.70);
        System.out.println("Base Scoop : " + baseScoop.getDescription() + " = $" + baseScoop.getCost());

        OrderCost sauce = new ChocolateSauce(baseScoop);
        OrderCost sprinkled = new Sprinkles(sauce);
        OrderCost nutty = new Nuts(sprinkled);
        System.out.println("With extras: " + nutty.getDescription() + " = $" + nutty.getCost());
        OrderCost gift = new GiftBox(new CaramelSauce(new ScoopIceCream("Vanilla", 2.50)));
        System.out.println("Gift: " + gift.getDescription() + " = $" + gift.getCost());
        OrderCost delivered = new ExpressDelivery(new ScheduledDelivery(cake));
        System.out.println("Cake delivered: " + delivered.getDescription() + " = $" + delivered.getCost());
        System.out.println();

        System.out.println("=====Decorator Customization Factory=====");
        OrderCost decorator = new ScoopIceCream("Strawberry", 2.70);
        decorator = CustomizationFactory.apply(CustomizationType.CHOCOLATE_SAUCE, decorator);
        decorator = CustomizationFactory.apply(CustomizationType.SPRINKLES, decorator);
        System.out.println("Chosen decorator: " + decorator.getDescription() + " = $" + decorator.getCost());
        System.out.println();

        System.out.println("=====Customization Type ====== ");
        for (CustomizationType type : CustomizationType.values()) {
            System.out.println(type + " -> label \"" + type.getLabel() + "\", group " + type.getGroupForDisplay());
        }
        System.out.println();





    }
}
