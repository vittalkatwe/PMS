package org.example.socialmediafirst.entities;


import jakarta.persistence.Embeddable;

import java.io.Serializable;

@Embeddable
public class MealOption implements Serializable {
    private boolean available;
    private boolean included; // true = free/included, false = paid
    private double price;

    public MealOption() {}

    public MealOption(boolean available, boolean included, double price) {
        this.available = available;
        this.included = included;
        this.price = price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public boolean isIncluded() {
        return included;
    }

    public void setIncluded(boolean included) {
        this.included = included;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}

