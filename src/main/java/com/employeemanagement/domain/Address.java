package com.employeemanagement.domain;

import java.util.Objects;

public final class Address {
    private final String street;
    private final String city;
    private final String state;
    private final String postalCode;
    private final String country;

    public Address(String street, String city, String state, String postalCode, String country) {
        this.street = Objects.requireNonNull(street, "street");
        this.city = Objects.requireNonNull(city, "city");
        this.state = Objects.requireNonNull(state, "state");
        this.postalCode = Objects.requireNonNull(postalCode, "postalCode");
        this.country = Objects.requireNonNull(country, "country");
    }

    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public String getCountry() {
        return country;
    }
}
