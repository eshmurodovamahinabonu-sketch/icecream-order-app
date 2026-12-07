package com.icecream.product;

public class ProductFactory {


    private ProductFactory() {
    }

    // the customer types the position in this list, starting from 1
    public static String[] getMenu() {
        return new String[]{"Vanilla scoop", "Chocolate scoop", "Strawberry scoop",
                "Ice cream cake", "Gift card", "Monthly pass"};
    }

    public static Product create(int choice) {
        switch (choice) {
            case 1:
                return new ScoopIceCream("Vanilla", 2.50);
            case 2:
                return new ScoopIceCream("Chocolate", 2.70);
            case 3:
                return new ScoopIceCream("Strawberry", 2.70);
            case 4:
                return new IceCreamCake(18.00);
            case 5:
                return new GiftCard(20.00);
            case 6:
                return new MonthlyPass(15.00);
            default:
                System.out.println("This product does not exist.");
                return null;
        }
    }
}