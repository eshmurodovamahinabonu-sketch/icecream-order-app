package com.icecream.exception;
// Thrown when a payment method does not have enough money.
// It is a checked exception, so the compiler forces us to handle it
// and the program never crashes because of a poor balance.
public class InsufficientBalanceException extends Exception {
    private final double required; //how much the order costs
    private final double available; //how much the customer has

    public InsufficientBalanceException(double required, double available) {
        // The parent class stores the message that the user will see
        super("Insufficient funds: $" + formatMoney(required)
                + " needed, $" + formatMoney(available) + " available.");
        this.required = required;
        this.available = available;
    }

    // Prints a number with exactly two digits after the point: 5.0 becomes "5.00".
    private static String formatMoney(double amount) {
        return String.format(java.util.Locale.US, "%.2f", amount);
    }

    public double getRequired() { return required; }
    public double getAvailable() { return available; }
}
