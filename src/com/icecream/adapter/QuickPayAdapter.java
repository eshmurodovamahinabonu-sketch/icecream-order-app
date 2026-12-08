package com.icecream.adapter;

import com.icecream.exception.InsufficientBalanceException;
import com.icecream.payment.Payable;

// The Adapter pattern: it makes QuickPayWallet look like a Payable.
// Order calls pay(dollars), and the adapter translates this into charge(cents).
public class QuickPayAdapter implements Payable {

    // The object we are adapting
    private final QuickPayWallet wallet;

    public QuickPayAdapter(QuickPayWallet wallet) {
        this.wallet = wallet;
    }

    @Override
    public void pay(double amount) throws InsufficientBalanceException {
        // Dollars to cents. Math.round avoids small errors like 12.499999
        long cents = Math.round(amount * 100);
        // The wallet only answers true or false, so we turn "false" into our exception
        if (!wallet.charge(cents)) {
            throw new InsufficientBalanceException(amount, getBalance());
        }
    }

    @Override
    public String getName() { return "QuickPay wallet " + wallet.getWalletId(); }

    // Cents back to dollars
    @Override
    public double getBalance() { return wallet.getFundsInCents() / 100.0; }
}