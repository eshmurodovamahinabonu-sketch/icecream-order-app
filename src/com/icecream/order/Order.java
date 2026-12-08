package com.icecream.order;

import com.icecream.customer.Customer;
import com.icecream.exception.InsufficientBalanceException;
import com.icecream.notification.OrderObserver;
import com.icecream.payment.CashbackEligible;
import com.icecream.payment.Payable;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Order {

    private final String orderNumber;
    private final Customer customer;
    private final List<OrderItem> items;
    private final List<OrderObserver> observers;
    private String status;

    public Order(Customer customer) {
        this.customer = customer;
        // the Singleton gives every order its own number
        this.orderNumber = OrderNumberGenerator.getInstance().nextOrderNumber();
        this.items = new ArrayList<>();
        this.observers = new ArrayList<>();
        this.status = "CREATED";
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getStatus() {
        return status;
    }

    // we return a copy so nobody can change our list from outside
    public List<OrderItem> getItems() {
        return new ArrayList<>(items);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public double getTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getCost();
        }
        return roundToTwoDecimals(total);
    }

    public void subscribe(OrderObserver observer) {
        observers.add(observer);
    }

    public void notifyObservers(String message) {
        for (OrderObserver observer : observers) {
            observer.update(message);
        }
    }

    public void addItem(OrderItem item) {
        if (item == null) {
            System.out.println("There is no item to add.");
            return;
        }
        if (!status.equals("CREATED")) {
            System.out.println("This order is already " + status + " - item was not added.");
            return;
        }
        items.add(item);
        notifyObservers("Added " + item.getDescription() + ". Order total: $" + money(getTotal()));
    }

    public void pay(Payable method) throws InsufficientBalanceException {
        if (!status.equals("CREATED")) {
            System.out.println("This order is already " + status + " - it cannot be paid.");
            return;
        }
        if (items.isEmpty()) {
            System.out.println("The order is empty - there is nothing to pay.");
            return;
        }
        double total = getTotal();
        // if there is not enough money this line throws and the status stays CREATED
        method.pay(total);
        status = "PAID";

        String message = "Order " + orderNumber + " is paid with " + method.getName()
                + ". Total: $" + money(total) + ".";
        // only some payment methods give cashback
        if (method instanceof CashbackEligible) {
            CashbackEligible eligible = (CashbackEligible) method;
            double cashback = eligible.calculateCashback(total);
            customer.getBonusBalance().add(cashback);
            message += " Cashback $" + money(cashback) + " was added to your bonus balance.";
        }
        notifyObservers(message);
    }

    public void cancel() {
        if (!status.equals("CREATED")) {
            System.out.println("This order is already " + status + " - it cannot be cancelled.");
            return;
        }
        status = "CANCELLED";
        notifyObservers("Order " + orderNumber + " was cancelled.");
    }

    private double roundToTwoDecimals(double value) {
        return Math.round(value * 100.0) / 100.0;
    }


    private String money(double amount) {
        return String.format(Locale.US, "%.2f", amount);
    }
}