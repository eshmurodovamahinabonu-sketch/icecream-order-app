package com.icecream.payment;

//Only payment methods that give money back implement this interface.
//Order checks for it after paying, so a method without cashback just skips it.
public interface CashbackEligible {
    // Returns how much cashback the customer gets for this amount
    double calculateCashback(double amount);
}
