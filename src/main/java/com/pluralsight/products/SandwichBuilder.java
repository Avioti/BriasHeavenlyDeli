package com.pluralsight.products;

import com.pluralsight.constants.BreadType;
import com.pluralsight.constants.Size;
import com.pluralsight.inventory.Ingredient;
import com.pluralsight.inventory.InventoryHandler;

/**
 * Builder pattern implementation for creating sandwiches.
 * Provides a fluent API for sandwich customization.
 */
public class SandwichBuilder {

    private Sandwich sandwich;
    private InventoryHandler inventory;

    public SandwichBuilder(InventoryHandler inventory) {
        this.inventory = inventory;
        this.sandwich = new Sandwich("Custom Sandwich");
    }

    public SandwichBuilder(String name, InventoryHandler inventory) {
        this.inventory = inventory;
        this.sandwich = new Sandwich(name);
    }

    public SandwichBuilder withName(String name) {
        sandwich.setName(name);
        return this;
    }

    public SandwichBuilder withSize(Size size) {
        sandwich.setSize(size);
        return this;
    }

    public SandwichBuilder withBread(BreadType breadType) {
        sandwich.setBreadType(breadType);
        return this;
    }

    public SandwichBuilder toasted(boolean toasted) {
        sandwich.setToasted(toasted);
        return this;
    }

    public SandwichBuilder addMeat(Ingredient meat) {
        sandwich.addMeat(meat);
        return this;
    }

    public SandwichBuilder addMeatByIndex(int index) {
        Ingredient meat = inventory.getMeatByIndex(index);
        if (meat != null) {
            sandwich.addMeat(meat);
        }
        return this;
    }

    public SandwichBuilder addCheese(Ingredient cheese) {
        sandwich.addCheese(cheese);
        return this;
    }

    public SandwichBuilder addCheeseByIndex(int index) {
        Ingredient cheese = inventory.getCheeseByIndex(index);
        if (cheese != null) {
            sandwich.addCheese(cheese);
        }
        return this;
    }

    public SandwichBuilder addTopping(Ingredient topping) {
        sandwich.addTopping(topping);
        return this;
    }

    public SandwichBuilder addToppingByIndex(int index) {
        Ingredient topping = inventory.getToppingByIndex(index);
        if (topping != null) {
            sandwich.addTopping(topping);
        }
        return this;
    }

    public SandwichBuilder addSauce(Ingredient sauce) {
        sandwich.addSauce(sauce);
        return this;
    }

    public SandwichBuilder addSauceByIndex(int index) {
        Ingredient sauce = inventory.getSauceByIndex(index);
        if (sauce != null) {
            sandwich.addSauce(sauce);
        }
        return this;
    }

    /**
     * Gets the current price during building.
     */
    public double getCurrentPrice() {
        return sandwich.getPrice();
    }

    /**
     * Gets the sandwich being built (for preview).
     */
    public Sandwich preview() {
        return sandwich;
    }

    /**
     * Builds and returns the completed sandwich.
     */
    public Sandwich build() {
        return sandwich;
    }

    /**
     * Resets the builder for a new sandwich.
     */
    public SandwichBuilder reset() {
        this.sandwich = new Sandwich("Custom Sandwich");
        return this;
    }
}

