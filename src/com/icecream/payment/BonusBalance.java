package com.icecream.payment;

import com.icecream.exception.InsufficientBalanceException;

//Bonus points of the customer.  1 point = $1.
public class BonusBalance implements Payable{
    private double points;
    public BonusBalance(double points){
        this.points = points;
    }
    @Override
    public void pay(double amount) throws InsufficientBalanceException {
        // Not enough points: stop here and tell the caller with an exception
        if (amount > points){
            throw new InsufficientBalanceException(amount, points);
        }
        points = points - amount;
    }

    // Used by Order to add the cashback from the bank card
    public void add(double amount){
        points = points + amount;
    }

    @Override
    public double getBalance() {
        return points;
    }
    @Override
    public String getName(){
        return "BonusBalance";
    }
}
