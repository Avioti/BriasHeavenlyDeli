package com.pluralsight.products;

import com.pluralsight.constants.BreadType;
import com.pluralsight.constants.Size;
import com.pluralsight.core.Orderable;
import com.pluralsight.inventory.Ingredient;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a sandwich with customizable ingredients.
 * Base class for all sandwich types.
 */
public class Sandwich implements Orderable {

    private String name;
    private Size size;
    private BreadType breadType;
    private boolean toasted;

    private List<Ingredient> meats;
    private List<Ingredient> cheeses;
    private List<Ingredient> toppings;
    private List<Ingredient> sauces;

    public Sandwich(String name) {
        this.name = name;
        this.size = Size.MEDIUM;
        this.breadType = BreadType.WHITE;
        this.toasted = false;

        this.meats = new ArrayList<>();
        this.cheeses = new ArrayList<>();
        this.toppings = new ArrayList<>();
        this.sauces = new ArrayList<>();
    }

    public Sandwich(String name, Size size, BreadType breadType) {
        this(name);
        this.size = size;
        this.breadType = breadType;
    }

    // Getters and Setters
    @Override
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Size getSize() {
        return size;
    }

    public void setSize(Size size) {
        this.size = size;
    }

    public BreadType getBreadType() {
        return breadType;
    }

    public void setBreadType(BreadType breadType) {
        this.breadType = breadType;
    }

    public boolean isToasted() {
        return toasted;
    }

    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }

    // Ingredient management
    public void addMeat(Ingredient meat) {
        meats.add(meat);
    }

    public void addCheese(Ingredient cheese) {
        cheeses.add(cheese);
    }

    public void addTopping(Ingredient topping) {
        toppings.add(topping);
    }

    public void addSauce(Ingredient sauce) {
        sauces.add(sauce);
    }

    public List<Ingredient> getMeats() {
        return new ArrayList<>(meats);
    }

    public List<Ingredient> getCheeses() {
        return new ArrayList<>(cheeses);
    }

    public List<Ingredient> getToppings() {
        return new ArrayList<>(toppings);
    }

    public List<Ingredient> getSauces() {
        return new ArrayList<>(sauces);
    }

    /**
     * Calculates the total price including base price and all ingredients.
     */
    @Override
    public double getPrice() {
        double total = size.getBasePrice();

        for (Ingredient meat : meats) {
            total += meat.getPrice();
        }
        for (Ingredient cheese : cheeses) {
            total += cheese.getPrice();
        }
        for (Ingredient topping : toppings) {
            total += topping.getPrice();
        }
        for (Ingredient sauce : sauces) {
            total += sauce.getPrice();
        }

        return total;
    }

    @Override
    public String getDisplayString() {
        return String.format("%s (%s %s) - $%.2f",
            name, size.toString(), breadType.toString(), getPrice());
    }

    /**
     * Gets a detailed description for receipts.
     */
    public String getDetailedDescription() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("  Size: %s\n", size.toString()));
        sb.append(String.format("  Bread: %s%s\n", breadType.toString(), toasted ? " (toasted)" : ""));

        if (!meats.isEmpty()) {
            sb.append("  Meats: ");
            sb.append(formatIngredientList(meats));
            sb.append("\n");
        }

        if (!cheeses.isEmpty()) {
            sb.append("  Cheeses: ");
            sb.append(formatIngredientList(cheeses));
            sb.append("\n");
        }

        if (!toppings.isEmpty()) {
            sb.append("  Toppings: ");
            sb.append(formatIngredientList(toppings));
            sb.append("\n");
        }

        if (!sauces.isEmpty()) {
            sb.append("  Sauces: ");
            sb.append(formatIngredientList(sauces));
            sb.append("\n");
        }

        return sb.toString();
    }

    private String formatIngredientList(List<Ingredient> ingredients) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ingredients.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(ingredients.get(i).getName());
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return getDisplayString();
    }
}
