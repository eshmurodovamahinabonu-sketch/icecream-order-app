package com.icecream.payment;

import com.icecream.exception.InsufficientBalanceException;
// A contruct for anything the customer can pay with.
// Order works only with this type, so it does not need to know
// if the money comes from a card, bonus points or a wallet.

public interface Payable {
    // Takes the money. Throws our own exception if there is not enough.
    void pay(double amount) throws InsufficientBalanceException;
    // Short text for the payment menu, for example "Bonus balance"
    String getName();
    //How much money is left
    double getBalance();
}
