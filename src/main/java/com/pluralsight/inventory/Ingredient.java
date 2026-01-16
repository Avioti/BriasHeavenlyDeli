package com.pluralsight.inventory;

/**
 * Represents ingredient types that can be added to sandwiches.
 */
public class Ingredient {

    private String name;
    private double price;
    private IngredientCategory category;

    public Ingredient(String name, double price, IngredientCategory category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public IngredientCategory getCategory() {
        return category;
    }

    @Override
    public String toString() {
        if (price > 0) {
            return String.format("%s (+$%.2f)", name, price);
        }
        return name;
    }

    /**
     * Enum for ingredient categories.
     */
    public enum IngredientCategory {
        MEAT,
        CHEESE,
        TOPPING,
        SAUCE
    }
}

