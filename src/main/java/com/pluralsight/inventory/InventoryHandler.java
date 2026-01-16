package com.pluralsight.inventory;

import com.pluralsight.inventory.Ingredient.IngredientCategory;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages all available inventory items including ingredients, sides, and drinks.
 * Provides centralized access to all menu items.
 */
public class InventoryHandler {

    private List<Ingredient> meats;
    private List<Ingredient> cheeses;
    private List<Ingredient> toppings;
    private List<Ingredient> sauces;

    public InventoryHandler() {
        initializeMeats();
        initializeCheeses();
        initializeToppings();
        initializeSauces();
    }

    private void initializeMeats() {
        meats = new ArrayList<>();
        meats.add(new Ingredient("Steak", 1.50, IngredientCategory.MEAT));
        meats.add(new Ingredient("Ham", 1.00, IngredientCategory.MEAT));
        meats.add(new Ingredient("Salami", 1.00, IngredientCategory.MEAT));
        meats.add(new Ingredient("Roast Beef", 1.25, IngredientCategory.MEAT));
        meats.add(new Ingredient("Chicken", 1.00, IngredientCategory.MEAT));
        meats.add(new Ingredient("Bacon", 1.50, IngredientCategory.MEAT));
        meats.add(new Ingredient("Turkey", 1.00, IngredientCategory.MEAT));
        meats.add(new Ingredient("Buffalo Chicken", 1.50, IngredientCategory.MEAT));
    }

    private void initializeCheeses() {
        cheeses = new ArrayList<>();
        cheeses.add(new Ingredient("American", 0.75, IngredientCategory.CHEESE));
        cheeses.add(new Ingredient("Provolone", 0.75, IngredientCategory.CHEESE));
        cheeses.add(new Ingredient("Cheddar", 0.75, IngredientCategory.CHEESE));
        cheeses.add(new Ingredient("Swiss", 0.75, IngredientCategory.CHEESE));
        cheeses.add(new Ingredient("Pepper Jack", 0.75, IngredientCategory.CHEESE));
        cheeses.add(new Ingredient("Mozzarella", 0.75, IngredientCategory.CHEESE));
        cheeses.add(new Ingredient("Havarti", 0.75, IngredientCategory.CHEESE));
    }

    private void initializeToppings() {
        toppings = new ArrayList<>();
        // Free toppings
        toppings.add(new Ingredient("Lettuce", 0.00, IngredientCategory.TOPPING));
        toppings.add(new Ingredient("Tomatoes", 0.00, IngredientCategory.TOPPING));
        toppings.add(new Ingredient("Onions", 0.00, IngredientCategory.TOPPING));
        toppings.add(new Ingredient("Peppers", 0.00, IngredientCategory.TOPPING));
        toppings.add(new Ingredient("Jalapeños", 0.00, IngredientCategory.TOPPING));
        toppings.add(new Ingredient("Pickles", 0.00, IngredientCategory.TOPPING));
        toppings.add(new Ingredient("Cucumbers", 0.00, IngredientCategory.TOPPING));
        toppings.add(new Ingredient("Mushrooms", 0.00, IngredientCategory.TOPPING));
        toppings.add(new Ingredient("Guacamole", 0.50, IngredientCategory.TOPPING)); // Premium
    }

    private void initializeSauces() {
        sauces = new ArrayList<>();
        sauces.add(new Ingredient("Mayo", 0.00, IngredientCategory.SAUCE));
        sauces.add(new Ingredient("Mustard", 0.00, IngredientCategory.SAUCE));
        sauces.add(new Ingredient("Ketchup", 0.00, IngredientCategory.SAUCE));
        sauces.add(new Ingredient("Ranch", 0.00, IngredientCategory.SAUCE));
        sauces.add(new Ingredient("Thousand Island", 0.00, IngredientCategory.SAUCE));
        sauces.add(new Ingredient("Vinaigrette", 0.00, IngredientCategory.SAUCE));
        sauces.add(new Ingredient("Chipotle Mayo", 0.00, IngredientCategory.SAUCE));
        sauces.add(new Ingredient("Truffle Aioli", 0.50, IngredientCategory.SAUCE)); // Premium
        sauces.add(new Ingredient("House Special Sauce", 0.00, IngredientCategory.SAUCE));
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

    public Ingredient getMeatByIndex(int index) {
        if (index < 1 || index > meats.size()) {
            return null;
        }
        return meats.get(index - 1);
    }

    public Ingredient getCheeseByIndex(int index) {
        if (index < 1 || index > cheeses.size()) {
            return null;
        }
        return cheeses.get(index - 1);
    }

    public Ingredient getToppingByIndex(int index) {
        if (index < 1 || index > toppings.size()) {
            return null;
        }
        return toppings.get(index - 1);
    }

    public Ingredient getSauceByIndex(int index) {
        if (index < 1 || index > sauces.size()) {
            return null;
        }
        return sauces.get(index - 1);
    }
}

