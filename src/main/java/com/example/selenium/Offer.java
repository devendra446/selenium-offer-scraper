package com.example.selenium;

public class Offer {

    private String carName;
    private String description;

    public Offer(String carName, String description) {
        this.carName = carName;
        this.description = description;
    }

    public String getCarName() {
        return carName;
    }

    public String getDescription() {
        return description;
    }
}
