package com.icecream.customer;

import com.icecream.payment.BonusBalance;

public class Customer {

    private String name;
    private String phone;
    private String email;
    private ShippingAddress address;
    private BonusBalance bonusBalance;

    public Customer(String name, String phone, String email, ShippingAddress address) {
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.address = address;
        // every new customer starts with a welcome bonus
        this.bonusBalance = new BonusBalance(10.00);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            System.out.println("Name cannot be empty - name was not changed.");
            return;
        }
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        if (phone == null || phone.isBlank()) {
            System.out.println("Phone cannot be empty - phone was not changed.");
            return;
        }
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            System.out.println("Email must contain @ - email was not changed.");
            return;
        }
        this.email = email;
    }

    public ShippingAddress getAddress() {
        return address;
    }

    public BonusBalance getBonusBalance() {
        return bonusBalance;
    }
}

