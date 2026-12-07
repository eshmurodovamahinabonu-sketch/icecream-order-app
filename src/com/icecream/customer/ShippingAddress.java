package com.icecream.customer;

public class ShippingAddress {

    private String city;
    private String street;
    private String building;

    public ShippingAddress(String city, String street, String building) {
        this.city = city;
        this.street = street;
        this.building = building;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        if (city == null || city.isBlank()) {
            System.out.println("City cannot be empty - city was not changed.");
            return;
        }
        this.city = city;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        if (street == null || street.isBlank()) {
            System.out.println("Street cannot be empty - street was not changed.");
            return;
        }
        this.street = street;
    }

    public String getBuilding() {
        return building;
    }

    public void setBuilding(String building) {
        if (building == null || building.isBlank()) {
            System.out.println("Building cannot be empty - building was not changed.");
            return;
        }
        this.building = building;
    }

    @Override
    public String toString() {
        return street + " " + building + ", " + city;
    }
}