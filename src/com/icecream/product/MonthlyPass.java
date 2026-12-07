package com.icecream.product;

public class MonthlyPass extends DigitalProduct {

    private int scoopsPerMonth;

    public MonthlyPass(double price) {
        super("Monthly pass", price);
        this.scoopsPerMonth = 10;
    }

    public int getScoopsPerMonth() {
        return scoopsPerMonth;
    }

    public void setScoopsPerMonth(int scoopsPerMonth) {
        if (scoopsPerMonth <= 0) {
            System.out.println("Scoops must be positive - scoops were not changed.");
            return;
        }
        this.scoopsPerMonth = scoopsPerMonth;
    }

    @Override
    public String getDescription() {
        return "Monthly pass (" + scoopsPerMonth + " scoops)";
    }
}