package com.icecream.adapter;

// Pretended as this is a class from another company. We cannot change it.
// It does NOT implement Payable and counts money in cents, not dollars.
public class QuickPayWallet {

    private final String walletId;
    private long fundsInCents;

    public QuickPayWallet(String walletId, long fundsInCents) {
        this.walletId = walletId;
        this.fundsInCents = fundsInCents;
    }

    // Returns true if the money was taken, false if there was not enough
    public boolean charge(long cents) {
        if (cents > fundsInCents) {
            return false;
        }
        fundsInCents = fundsInCents - cents;
        return true;
    }

    public long getFundsInCents() { return fundsInCents; }
    public String getWalletId() { return walletId; }
}
