package com.pluralsight.inventory;

import com.pluralsight.constants.Size;

/**
 * Represents a drink item with size options.
 */
public class Drink extends Food {

    private static final double SMALL_PRICE = 2.00;
    private static final double MEDIUM_PRICE = 2.50;
    private static final double LARGE_PRICE = 3.00;

    private Size size;
    private String flavor;

    public Drink(Size size, String flavor) {
        super(flavor + " (" + size.getDisplayName() + ")", calculatePrice(size));
        this.size = size;
        this.flavor = flavor;
    }

    public Drink(Size size) {
        this(size, "Fountain Drink");
    }

    private static double calculatePrice(Size size) {
        switch (size) {
            case SMALL:
                return SMALL_PRICE;
            case MEDIUM:
                return MEDIUM_PRICE;
            case LARGE:
                return LARGE_PRICE;
            default:
                return MEDIUM_PRICE;
        }
    }

    public Size getSize() {
        return size;
    }

    public String getFlavor() {
        return flavor;
    }

    @Override
    public String getDisplayString() {
        return String.format("%s %s - $%.2f", size.getDisplayName(), flavor, getPrice());
    }

    // Available flavors
    public static final String[] FLAVORS = {
        "Cola",
        "Lemonade",
        "Iced Tea",
        "Water",
        "Orange Juice",
        "Sprite",
        "Root Beer"
    };
}

