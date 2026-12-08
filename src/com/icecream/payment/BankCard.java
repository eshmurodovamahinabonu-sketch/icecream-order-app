package com.icecream.payment;

import com.icecream.exception.InsufficientBalanceException;

// A bank card. It implements two interfaces:
// Payable (it can pay) and CashbackEligible (it gives 2% back).
public class BankCard implements Payable, CashbackEligible {

    // The cashback rate is fixed, so it is a constant
    private static final double CASHBACK_RATE = 0.02;

    private final String cardNumber;
    private double balance;

    public BankCard(String cardNumber, double balance) {
        this.cardNumber = cardNumber;
        this.balance = balance;
    }

    @Override
    public void pay(double amount) throws InsufficientBalanceException {
        // Not enough money: stop here and tell the caller with an exception
        if (amount > balance) {
            throw new InsufficientBalanceException(amount, balance);
        }
        balance = balance - amount;
    }

    @Override
    public double calculateCashback(double amount) {
        // Multiply by 100, round, divide by 100: this keeps 2 digits after the point
        return Math.round(amount * CASHBACK_RATE * 100) / 100.0;
    }

    @Override
    public String getName() {
        // Show only the last 4 digits, so the full number stays hidden
        return "Bank card ending " + cardNumber.substring(cardNumber.length() - 4);
    }

    @Override
    public double getBalance() { return balance; }
}
