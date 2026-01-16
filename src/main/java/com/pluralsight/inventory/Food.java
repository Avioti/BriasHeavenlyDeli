package com.pluralsight.inventory;

import com.pluralsight.core.Orderable;

/**
 * Abstract base class for all food items.
 * Provides common properties and behavior for food products.
 */
public abstract class Food implements Orderable {

    protected String name;
    protected double price;
    protected String description;

    public Food(String name, double price) {
        this.name = name;
        this.price = price;
        this.description = "";
    }

    public Food(String name, double price, String description) {
        this.name = name;
        this.price = price;
        this.description = description;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String getDisplayString() {
        return String.format("%s - $%.2f", name, price);
    }

    @Override
    public String toString() {
        return getDisplayString();
    }
}

